package com.example.shop.ch2_2.step1_setup.ex03_connections;

import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.jdbc.datasource.DelegatingDataSource;

// Counts the calls of getConnection() and how many connections are not closed yet.
public class CountingDataSource extends DelegatingDataSource {

    private int count;
    private int open;

    public CountingDataSource(DataSource target) {
        super(target);
    }

    @Override
    public Connection getConnection() throws SQLException {
        count++;
        open++;
        Connection connection = super.getConnection();
        // hands out the same connection, but notices close()
        return (Connection) Proxy.newProxyInstance(Connection.class.getClassLoader(),
                new Class<?>[] {Connection.class},
                (proxy, method, args) -> {
                    if (method.getName().equals("close")) {
                        open--;
                    }
                    return method.invoke(connection, args);
                });
    }

    public int getCount() {
        return count;
    }

    public int getOpen() {
        return open;
    }
}
