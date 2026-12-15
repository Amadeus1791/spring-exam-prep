package com.example.shop.ch2_3.step4_attributes.ex16_isolation;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.sql.DataSource;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.3, Step 4: More attributes.
 * Slides: "Dirty read", "Non-repeatable read", "Phantom read".
 * Two connections to one H2 database, each with its own transaction: A changes, B reads.
 * The level under test is set on B. @Transactional(isolation = ...) sets the same level on the connection.
 * Product 2 (the TV) costs 1299, the table has three products.
 */
public class Main {

    static DataSource dataSource;

    public static void main(String[] args) throws SQLException {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        dataSource = context.getBean(DataSource.class);
        System.out.println("--- dirty read");
        dirtyRead(Connection.TRANSACTION_READ_UNCOMMITTED, "READ_UNCOMMITTED");
        dirtyRead(Connection.TRANSACTION_READ_COMMITTED, "READ_COMMITTED  ");
        System.out.println("--- non-repeatable read");
        nonRepeatableRead(Connection.TRANSACTION_READ_COMMITTED, "READ_COMMITTED  ");
        nonRepeatableRead(Connection.TRANSACTION_REPEATABLE_READ, "REPEATABLE_READ ");
        System.out.println("--- phantom read");
        phantomRead(Connection.TRANSACTION_READ_COMMITTED, "READ_COMMITTED  ");
        phantomRead(Connection.TRANSACTION_SERIALIZABLE, "SERIALIZABLE    ");
        context.close();
    }

    static void dirtyRead(int level, String name) throws SQLException {
        Connection a = open(Connection.TRANSACTION_READ_COMMITTED);
        Connection b = open(level);
        setPrice(a, 999);                      // A: price 999, not committed
        int seen = readPrice(b);               // B: reads the price
        a.rollback();                          // A: rolls back, 1299 again
        b.commit();
        System.out.println(name + " B sees " + seen);
        a.close();
        b.close();
    }

    static void nonRepeatableRead(int level, String name) throws SQLException {
        Connection a = open(Connection.TRANSACTION_READ_COMMITTED);
        Connection b = open(level);
        int first = readPrice(b);              // B: reads the price
        setPrice(a, 999);                      // A: price 999
        a.commit();                            // A: commits
        int second = readPrice(b);             // B: reads the price again
        b.commit();
        System.out.println(name + " B sees " + first + ", then " + second);
        setPrice(a, 1299);                     // back to the start
        a.commit();
        a.close();
        b.close();
    }

    static void phantomRead(int level, String name) throws SQLException {
        Connection a = open(Connection.TRANSACTION_READ_COMMITTED);
        Connection b = open(level);
        int first = countProducts(b);          // B: SELECT COUNT(*) FROM product
        addProduct(a);                         // A: INSERT a fourth product
        a.commit();                            // A: commits
        int second = countProducts(b);         // B: the same query again
        b.commit();
        System.out.println(name + " B counts " + first + ", then " + second);
        run(a, "DELETE FROM product WHERE id = 4");    // back to the start
        a.commit();
        a.close();
        b.close();
    }

    // a connection with its own transaction: auto-commit off, the given isolation level
    static Connection open(int level) throws SQLException {
        Connection connection = dataSource.getConnection();
        connection.setAutoCommit(false);
        connection.setTransactionIsolation(level);
        return connection;
    }

    static void setPrice(Connection connection, int price) throws SQLException {
        run(connection, "UPDATE product SET price = " + price + " WHERE id = 2");
    }

    static void addProduct(Connection connection) throws SQLException {
        run(connection, "INSERT INTO product (id, name, price, stock) VALUES (4, 'Sony A7', 1999, 1)");
    }

    static int readPrice(Connection connection) throws SQLException {
        return query(connection, "SELECT price FROM product WHERE id = 2");
    }

    static int countProducts(Connection connection) throws SQLException {
        return query(connection, "SELECT COUNT(*) FROM product");
    }

    static void run(Connection connection, String sql) throws SQLException {
        Statement statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();
    }

    static int query(Connection connection, String sql) throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet result = statement.executeQuery(sql);
        result.next();
        int value = result.getInt(1);
        statement.close();
        return value;
    }
}
