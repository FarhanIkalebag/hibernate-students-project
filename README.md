# Hibernate Student Management Project

This is Hibernate ORM project built with Maven and Java, integrating MySQL for database persistence to understand the mechanics of Hibernate, by mapping Java objects to Database as MySQL.

## Project Description
In this project, a database named **hibernatedb** is created.  
Inside the database, a **Student** table is generated using Hibernate with the following fields:

- `id` – Auto-incremented primary key  
- `name` – Student name  
- `marks` – Student marks  
- `email` – Student email  

## Technologies Used
- Java
- Hibernate
- MySQL
- Eclipse IDE
- Git & GitHub

## Hibernate Configuration
The project uses a `hibernate.cfg.xml` file to configure:
- MySQL JDBC Driver
- Database URL, username, and password
- Hibernate dialect
- SQL logging
- Entity mapping

## Entity Mapping
The `Student` class is mapped using Hibernate annotations:
- `@Entity`
- `@Table`
- `@Id`
- `@GeneratedValue`
- `@Column`

## Application Flow
1. Configure Hibernate using `hibernate.cfg.xml`
2. Create `Student` entity class with annotations
3. Build `SessionFactory`
4. Open Hibernate session
5. Begin transaction
6. Accept student details (name, marks, email) from user
7. Save the student object to the database
8. Commit transaction and close session

## Purpose
This project is created for learning purposes to understand:
- Hibernate configuration
- Annotation-based mapping
- Object Relational Mapping (ORM)
- Database insertion using Hibernate

## Author
me 
