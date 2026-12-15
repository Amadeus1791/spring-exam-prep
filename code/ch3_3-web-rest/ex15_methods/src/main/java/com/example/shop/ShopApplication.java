package com.example.shop;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class ShopApplication {

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder.rootUri("http://localhost:8080").build();
    }

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        RestTemplate rest = context.getBean(RestTemplate.class);

        ResponseEntity<Integer> entity = rest.getForEntity("/stock/{id}", Integer.class, 1);
        System.out.println("getForEntity:    " + entity.getStatusCode() + ", " + entity.getHeaders().getContentType()
                + ", body " + entity.getBody());

        Map<String, Object> variables = new HashMap<>();
        variables.put("id", 2);
        System.out.println("with a Map:      " + rest.getForObject("/stock/{id}", Integer.class, variables));

        Reservation reservation = new Reservation(1, 2);
        String body = rest.postForObject("/stock/reservations", reservation, String.class);
        System.out.println("postForObject:   " + body);
        URI location = rest.postForLocation("/stock/reservations", reservation);
        System.out.println("postForLocation: " + location);

        rest.put("/stock/{id}", 20, 1);
        System.out.println("after put:       " + rest.getForObject("/stock/{id}", Integer.class, 1));
        rest.delete("/stock/{id}", 3);
        List<?> plain = rest.getForObject("/stock/reservations", List.class);
        System.out.println("List.class:  " + plain.get(0).getClass().getSimpleName() + " " + plain.get(0));
        var listType = new ParameterizedTypeReference<List<Reservation>>() { };
        ResponseEntity<List<Reservation>> answer =
                rest.exchange("/stock/reservations", HttpMethod.GET, null, listType);
        List<Reservation> reservations = answer.getBody();
        System.out.println("exchange:    " + answer.getStatusCode() + ", " + reservations.get(0));
        context.close();
    }
}
