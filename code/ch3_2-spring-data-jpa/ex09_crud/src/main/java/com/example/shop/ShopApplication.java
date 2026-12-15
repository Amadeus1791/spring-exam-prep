package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        ProductRepository products = context.getBean(ProductRepository.class);
        products.saveAll(SampleData.products());
        System.out.println("count:          " + products.count());
        System.out.println("findById(1):    " + products.findById(1L));
        System.out.println("findById(99):   " + products.findById(99L));
        System.out.println("existsById(5):  " + products.existsById(5L));
        products.deleteById(5L);
        System.out.println("after delete:   " + products.count());
        Product watch = products.save(new Product("Apple Watch", "Apple", 449));
        System.out.println("saved, id:      " + watch.getId());
        context.close();
    }
}
