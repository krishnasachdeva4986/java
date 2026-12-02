# Smart Student Management System

Console app: Java + JDBC + MySQL + multithreading.

## Setup
1. Run `schema.sql` in MySQL.
2. Download the MySQL Connector/J jar (e.g. `mysql-connector-j-8.x.jar`).
3. Set credentials (defaults: `root` / `root`, `jdbc:mysql://localhost:3306/college_db`):
   `DB_URL`, `DB_USER`, `DB_PASSWORD` environment variables.

## Compile and run
```
javac -cp ".:mysql-connector-j-8.x.jar" *.java
java  -cp ".:mysql-connector-j-8.x.jar" Main        # Windows: use ; instead of :
```

## Menu
1-7: JDBC CRUD/search. 8: Tasks 1, 3, 4 (pool of 5, synchronized counter, Semaphore(3)).
9: Task 2 (three concurrent reports). 10: Task 5 (Producer-Consumer, ArrayBlockingQueue(5), poison pills).

Emails in menu 8 and 10 get a per-run suffix so the UNIQUE constraint does not break repeat runs.
