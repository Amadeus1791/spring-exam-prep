package com.example.shop;

import org.h2.tools.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Chapter 3.2, Step 1, slide "Test data: schema.sql and data.sql".
 * Run once with the default in-memory H2 (embedded), once against an H2 server over TCP (not embedded),
 * once against the server with spring.sql.init.mode=always (runs.txt).
 * The H2 server is started here only so that the example needs no database of its own.
 */
@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) throws Exception {
        Server h2 = Server.createTcpServer("-tcpPort", "9092", "-ifNotExists").start();
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        ProductRepository products = context.getBean(ProductRepository.class);
        try {
            System.out.println("products: " + products.findAll());
        } catch (Exception e) {
            Throwable cause = e;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            System.out.println("findAll fails: " + cause.getClass().getSimpleName());
            String[] lines = cause.getMessage().split("\n");
            System.out.println(lines[0]);
        }
        context.close();
        h2.stop();
    }
}
