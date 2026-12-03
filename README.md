# JDBC Learning

A beginner-level Java project for learning **JDBC (Java Database Connectivity)** with **MySQL**. The examples demonstrate how a Java application connects to a MySQL database and performs common CRUD operations using `Statement` and `PreparedStatement`.

## Parts Covered

| File | Topic |
|---|---|
| `JdbcUtil.java` | Reusable utility methods for loading the MySQL driver, creating a connection, and closing resources |
| `Part01_Skeleton.java` | Basic JDBC structure: load driver, establish connection, create statement, execute query, and close resources |
| `Part02_InsertQuery.java` | Insert multiple records using `Statement` |
| `Part03_UpadateQuery.java` | Update a record using `Statement` |
| `Part04_SelectQuery.java` | Retrieve and display records using `SELECT` and `ResultSet` |
| `Part05_DeleteQuery.java` | Delete a record using `Statement` |
| `Part06_UserInput.java` | Insert user-provided data using `PreparedStatement` |
| `Part07_UpdateQueryWithPreparedStatement.java` | Update a record using user input and `PreparedStatement` |
| `Part08_DeleteQueryWithPreparedStatement.java` | Delete a record using user input and `PreparedStatement` |
| `Part09_SelectQueryWithPreparedStatement.java` | Retrieve a record by ID using user input and `PreparedStatement` |
| `Part10_LaunchBatch.java` | Execute multiple update operations as a JDBC batch |

## Technologies

- Java
- JDBC
- MySQL
- MySQL Connector/J (JDBC driver)

## Prerequisites

Before running the examples, make sure you have:

1. A JDK installed.
2. MySQL Server installed and running.
3. MySQL Connector/J added to the project's classpath.
4. Basic knowledge of Java and SQL.

## Database Setup

The source files expect a database named `jdbclearning` and a table named `studentinfo`.

Run the following SQL in MySQL:

```sql
CREATE DATABASE jdbclearning;

USE jdbclearning;

CREATE TABLE studentinfo (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    city VARCHAR(100)
);
```

Optional sample records:

```sql
INSERT INTO studentinfo (id, name, age, city)
VALUES
    (1, 'Rayan', 17, 'Dhaka'),
    (2, 'Samiul', 18, 'Dhaka'),
    (3, 'Azam', 14, 'Dhaka'),
    (4, 'Abdullah', 13, 'Dhaka');
```

Some examples insert these same IDs. If you run an insert example more than once, MySQL may report a duplicate-primary-key error. Clear the table or use different IDs before running it again.

## Database Configuration

The current examples use these connection settings:

- **Database URL:** `jdbc:mysql://localhost:3306/jdbclearning`
- **Username:** `root`
- **Password:** configured directly in the Java source

Update the connection settings in `JdbcUtil.java` and in the standalone examples (`Part01_Skeleton.java`, `Part02_InsertQuery.java`, and `Part03_UpadateQuery.java`) to match your local MySQL configuration.

> **Security note:** The current source code contains a hard-coded database password. Do not publish real passwords to GitHub. For a real project, read credentials from environment variables or an external configuration file that is excluded from version control.

## Running the Examples

1. Clone or download this repository.
2. Open the project in your IDE, or use a terminal.
3. Create the database and table using the SQL above.
4. Add the MySQL Connector/J JAR to the project's classpath.
5. Set the correct database username and password.
6. Run the Java class for the part you want to practise.

For example, from a terminal (after configuring the MySQL Connector/J JAR path):

```bash
javac -cp ".;path/to/mysql-connector-j.jar" JdbcUtil.java Part04_SelectQuery.java
java -cp ".;path/to/mysql-connector-j.jar" Part04_SelectQuery
```

The classpath separator shown above (`;`) is for Windows. On macOS or Linux, use `:` instead.

`Part01_Skeleton.java`, `Part02_InsertQuery.java`, and `Part03_UpadateQuery.java` contain their own connection setup. The other examples use `JdbcUtil.java`.

## Key JDBC Concepts Practised

- `Class.forName()` — loads the MySQL JDBC driver.
- `DriverManager.getConnection()` — establishes a database connection.
- `Connection` — represents the connection to the database.
- `Statement` — executes SQL statements directly.
- `PreparedStatement` — executes parameterized SQL statements.
- `executeUpdate()` — executes `INSERT`, `UPDATE`, and `DELETE` statements and returns the affected-row count.
- `executeQuery()` — executes a `SELECT` statement and returns a `ResultSet`.
- `ResultSet` — provides access to the rows returned by a query.
- `addBatch()` and `executeBatch()` — submit multiple operations as a batch.
- Resource closing — closes JDBC resources after use.

## Notes

- `PreparedStatement` is used in the later examples to bind values to SQL placeholders (`?`) rather than concatenate user input into SQL strings.
- `Part09_SelectQueryWithPreparedStatement.java` performs a `SELECT` operation, although its console prompt currently says the information needs to be deleted.
- `JdbcUtil.closeConnection()` currently closes the statement and connection. A more robust implementation should also close every `ResultSet` and preferably use **try-with-resources** to ensure resources are closed even when an exception occurs.
- The examples are separate practice programs, not a complete production-ready application.

## Learning Goal

The goal of this project is to build practical familiarity with JDBC fundamentals and MySQL integration before moving on to database access in Spring Boot.
