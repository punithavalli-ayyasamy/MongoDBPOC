package com.example.mongodbpoc;

import com.example.mongodbpoc.config.SearchProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(SearchProperties.class)
public class MongoDbPocApplication {

    public static void main(String[] args) {
        SpringApplication.run(MongoDbPocApplication.class, args);
    }
}
