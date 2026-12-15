package com.example.shop.ch2_2.step4_exceptions.ex16_families;

import org.springframework.dao.CannotAcquireLockException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.dao.QueryTimeoutException;
import org.springframework.dao.RecoverableDataAccessException;
import org.springframework.jdbc.BadSqlGrammarException;

/**
 * Chapter 2.2, Step 4: Exceptions.
 * Slide: "Three families under DataAccessException".
 */
public class Main {

    public static void main(String[] args) {
        // no database needed: only the class hierarchy
        show(BadSqlGrammarException.class);
        show(DataIntegrityViolationException.class);
        show(DuplicateKeyException.class);
        show(EmptyResultDataAccessException.class);
        show(QueryTimeoutException.class);
        show(CannotAcquireLockException.class);
        show(RecoverableDataAccessException.class);
    }

    // walks up the superclasses to the one right below DataAccessException
    static void show(Class<?> type) {
        Class<?> family = type;
        while (family.getSuperclass() != DataAccessException.class) {
            family = family.getSuperclass();
        }
        String name = family.getSimpleName().replace("DataAccessException", "");
        System.out.printf("%-33s %s%n", type.getSimpleName(), name);
    }
}
