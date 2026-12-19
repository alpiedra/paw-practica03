# Electrosa Backoffice

A Java web application for managing a catalog of electrical and household products.

## Overview

Electrosa Backoffice is a Jakarta EE 10 / Maven application organized with a layered structure for models, data access, database connection management, and web resources.

The repository includes a MySQL-backed DAO implementation, business model classes, JSP/CSS assets, and an application server configuration for deploying a WAR file.

## Features

- Manage products, warehouses, manufacturers, customers, and orders.
- Use a DAO layer for database access.
- Render forms and catalog pages with JSP.
- Configure a JDBC `DataSource` for application-server deployment.
- Provide application-specific exceptions and centralized logging.

## Technologies

- Java 21
- Jakarta EE 10
- Maven
- MySQL Connector/J
- JSP and JSTL
- HTML and CSS
- Apache NetBeans project metadata
- Apache Tomcat or another compatible Jakarta EE application server

## Project structure

```text
ConnectionManagerDS.java
almacenes/
  index.html
  style.css
maven/
  pom.xml
  src/main/java/es/unirioja/paw/
  src/main/resources/
  src/main/webapp/
```

## Requirements

- JDK 21
- Maven 3
- A Jakarta EE 10 compatible application server
- MySQL

## Build

```sh
cd maven
mvn clean package
```

The build creates `maven/target/backoffice.war`.

## Database setup

Configure an application-server JDBC resource named:

```text
java:comp/env/jdbc/electrosa
```

The application uses `com.mysql.cj.jdbc.Driver`-compatible MySQL configuration and expects the database and tables required by the DAO and model classes to already exist.

The repository is also an independent copy of the PAW practice for portfolio and demonstration purposes.
