# CRUD E-Commerce Application

## Overview

This project is a simple client–server Java web application built with Spring Boot and Thymeleaf.
It provides CRUD operations for managing users, products, categories, and orders in a small e-commerce system.

The application is divided into two parts:

- Server side – built with Spring Boot and Hibernate, implementing RESTful services, business logic, and database persistence using ORM.

- Client side – a web interface using Thymeleaf templates that communicates with the server via REST API.

## Features

### Core CRUD Operations

The application supports full CRUD (Create, Read, Update, Delete) functionality for: User, Product, Category and Order

It can also manage these relationships:

Each product belongs to one category.

Each user can create multiple orders.

Each order contains one or more products (many-to-many relationship).

> **_NOTE:_**  Full schema can be seen in file relationSchema.png

## Additional Features

### Filtering Orders by Price

Orders can be filtered by individual product price or total order price.

### Category Price Update

The system can update (increase or decrease) the price of all products of a specific category by a given percentage, if their price has not been changed in the last month.

## Running the Application

The whole application (server, client and database) are run from docker containers.

To run use this command in the root directory:

> docker compose up --build
