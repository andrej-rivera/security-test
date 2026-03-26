# Basic Security Test

## How To Run:
To run this project, simply just run the *SecurityApplication.java* file located in java\src\main\java\com\andre\security\SecurityApplication.java. Since this project contains no frontend, you can test the backend API using a software like Postman or Bruno and calling the API endpoints on http://localhost:8080. All of the endpoints are defined further down in this document.

## Purpose
The purpose of this project is to create a quick test-project that utilizes Spring Security and Spring JPA to make an simple application with user accounts. Spring JPA will be used to interact with a database (either postgresSQL OR in-memory h2-driver) while Spring Security will be used to authenticate users. Below, I will describe some key takeaways that I learned about the JPA and Security modules and what is needed to implement both of them together.

## Spring JPA
Spring JPA (Java Persistence API) is a framework that allows you to interact and access databases by boiling them down into entities and repositories. In a relational database, you have tables which store data and rows where each row defines a singular instance of data. In Spring JPA, you can kind of think of the entity class as a database table, contains columns that define how a data entry should be structured. A single entity of that class can be thought of as a row in the database. The database itself is interacted using repositories which serves as a CRUD interface (Create, Read, Update, Delete). It should be noted that when using Spring JPA, you don't need to write a single line of SQL; JPA handles creating tables and populating rows for you so all you need to do is provide a database that it can interact with.

In this project, I implemented the following files using Spring JPA annotation:

### UserEntity.java

This file defines the structure of a User entity. It defines that users must have an id, username, password, and roles. It also defines getters & setters for these attributes. There's nothing really special or complex about this file other than the fact that it uses the @Entity tag to define a class as an entity. I believe that in the backend, it's this class that actually creates and defines the columns for the User table.

### UserRepository.java

This file defines the structure for a repository that will act as an interface that interacts as the database. It extends the JpaRepository interface and implements only one method **findByUsername(String username)**. Behind the scenes, Spring JPA will implement that method by itself. The method basically functions like a query that returns an User entity in the database with a matching username. For the purposes of my project, I only ever needed to search for users by their username. However, you can make more query-style methods by following the guidelines listed [here](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html). Note that this interface uses that tag *@Repository* to mark it as a repository.

### JPA Takeaways
Honestly, Spring JPA is pretty straightforward and self-explanatory if you already know how relational databases work. The Entity class is the table, the Entity objects are rows in the table, and the Repository is used to perform CRUD operations on the actual database. I suppose in theory, you don't actually need to learn how to use SQL if you use Spring JPA, but it is nice to know for manual debugging/editing of the database.

## Spring Security
Spring security is a package that makes securing Spring Boot applications much easier. It allows you to authenticate users (verify identity) and authorize access to API calls depending on the role of the user.
The main things that you need to implement for Spring Security is:

### SecurityConfig.java (mainly for **Authorization**)
To start implementing Spring Security, you need to create a configuration file with the *@Configuration* and *@EnableWebSecurity* tags. I have named mine SecurityConfig.java


In this file, the following methods (beans) are implemented:

**1. public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception**

The purpose of this method is to set permissions for your API calls (eg: only users with the admin role can access "/admin/**" api calls, but calls like "/" can be accessed by anyone, user or not). Whenever you create an API call, you should update this configuration to match it.

**2. CustomUserDetailsService customUserDetailsService(UserRepository userRepository)**

UserDetailService is a service that Spring Security uses to obtain user details and helps verify users for authentication. The purpose of of making a method to creaate a custom UserDetailsService is so that Spring Security will instead obtain the user details from a database that we create instead of from in-memory. We actually implement the service in the file *CustomerUserDetailsService.java*.

**3. public PasswordEncoder passwordEncoder()**

This method defines a custom passwordEncoder which will be used to encode passwords before entering them into the database. A BCryptPasswordEncoder will be used as the encoder itself.

### CustomUserDetailsService.java (mainly for **Authentication**)
The next file that is needed to work with Spring Security is CustomUserDetailsService.java. As mentioned earlier, Spring Security uses a service named the UserDetailsService to obtain and load the data of users for authentication (eg: username, password, role). In our project, we implement a custom service so that we can connect Spring Security to our database which allows it to load users from our db instead of from memory (default).

The main method to note in this file is:

**1. public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException**

This method must be implemented as part of the UserDetailsService interface. The main function of this method is to take a string username as input, and then return a UserDetails object which contains the username, password, and roles of a user. To achieve this, my implementation utilizes the SpringJPA methods to pull a user from the repository (db); once they are found, a UserDetails object will be constructed from the entity pulled.

### Security Takeaways:
Basically, if you want to build a Spring Security project, you need to first implement a configuration file for Spring Security using the tags @Configuration and @EnableWebSecurity. Next, you implement a security filter chain in that configuration file so that you can determine what users can access what things.

If you want to further connect that Spring Security Project to a database, you'll need to implement a custom UserDetailsService which will serve as the intermediary between the DB and Spring Security.

## Other classes
The rest of the classes in this project implement the actual business logic of the code.

### UserService.java
The main method worth talking is the *public UserEntity signup(UserEntity user)* method. Using this method, you take in a UserEntity object as an input and create a new user from it. It uses the PasswordEncoder from Security to encode a password and the UserRepository from JPA to save a new user into the database. This single method is the culmination of all the setup that we had to make for JPA and Security prior and all it does is make an 'account' for the user. 

### UserController.java
This class implements the api endpoints for the application. I will describe each of the endpoints below:

**1. "http://localhost:8080/" - GET method index()**
This GET endpoint returns the string "hello, anyone can access this endpoint!". To access this endpoint, you simply need to visit it. You do not need to be a user or have any login details.
![alt text](images/image-2.png)
**2. "http://localhost:8080/home" - GET method home()**
This GET endpoint returns the string "If you are seeing this, you managed to login!". To access this endpoint, you must have a valid user authentication (e.g. you signed up and logged in to your account, now you can access /home!).
![alt text](images/image-3.png)

**3. "http://localhost:8080/admin" - GET method admin()**
This GET endpoint returns the string "If you are seeing this, you have the ADMIN role!". To access this endpoint, you must have a valid user authentication AND you have the ADMIN role, as specified when signing up.
![alt text](images/image-4.png)

**4. "http://localhost:8080/signup" - POST method signup()**
This POST endpoint returns the string "Signed up successfully! :D". To access this endpoint, you don't need to be a user. To properly use this endpoint, send a POST request with username, password, and roles as parameters. This endpoint uses the signup() method as defined in the *UserService* class to create a user account onto the database. 
![alt text](images/image.png)

**5. "http://localhost:8080/allUsers" - GET method allUsers()**
This GET endpoint returns the all UserEntity objects that exist in the database.. To access this endpoint, you must have a valid user authentication AND you have the ADMIN role, as specified when signing up.
![alt text](images/image-5.png)

## Main Project Specifications
- Java 21
- Spring Boot 4.03
  - Spring Starter Web
  - Spring Security
  - Spring JPA
  - h2 Database Driver