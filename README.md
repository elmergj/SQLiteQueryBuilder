# SQLite Query Builder

This is a lightweight and minimalistic Java-based tool designed to simplify the usage of SQLite through object-oriented programming. Its main goal is to create simple java projects easier by abstracting away the need to write raw SQL queries.

### Features

- A minimalist ORM-like interface built in Java.
- Allows quick interaction with SQLite databases using simple method calls.
- Abstracts tables and rows into Java objects.
- Built-in methods to perform common SQL operations like `SELECT`, `INSERT`, `UPDATE`, and `DELETE`.
- Ideal for learners and small projects where full ORM frameworks would be overkill.

### Why This Project?

This project is designed for simplicity and ease of learning. Instead of writing SQL strings manually, you use intuitive Java methods that map to database operations. This helps reduce syntax errors and makes your code cleaner and more readable.

### How It Works

The project provides:

- A 'Table' class that represents a SQLite table.
- A 'Row' class that encapsulates a single record in the table.
- Utility methods like `insert()`, `findById()`, `update()`, and `delete()` that perform the corresponding SQL commands under the hood.
- A connection manager to handle SQLite database access.

---

This tool is not intended to replace a full ORM like Hibernate or JPA, but rather to provide a fast and approachable way to work with SQLite in Java.

