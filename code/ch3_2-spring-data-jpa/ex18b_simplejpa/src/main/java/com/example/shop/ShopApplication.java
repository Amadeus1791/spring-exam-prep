package com.example.shop;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import jakarta.persistence.EntityManager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Chapter 3.2, Step 1, slide "SimpleJpaRepository: the class behind the interface".
 * What the target of the repository proxy (ex18) holds and how its methods are marked.
 */
@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) throws Exception {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        // the fields of SimpleJpaRepository that hold an EntityManager
        for (Field field : SimpleJpaRepository.class.getDeclaredFields()) {
            if (field.getType() == EntityManager.class) {
                System.out.println("field:   EntityManager " + field.getName());
            }
        }
        Transactional onClass = SimpleJpaRepository.class.getAnnotation(Transactional.class);
        System.out.println("class:   @Transactional(readOnly = " + onClass.readOnly() + ")");
        Method save = SimpleJpaRepository.class.getMethod("save", Object.class);
        System.out.println("save:    @Transactional(readOnly = " + save.getAnnotation(Transactional.class).readOnly() + ")");
        Method findAll = SimpleJpaRepository.class.getMethod("findAll");
        System.out.println("findAll: own @Transactional: " + (findAll.getAnnotation(Transactional.class) != null));

        context.close();
    }
}
