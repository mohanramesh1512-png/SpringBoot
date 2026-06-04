package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}

//@RestController
//class HelloController {
//
//    @GetMapping("/hello")
//    public String hello() {
//        return "Hello Springboot";
//    }
//
//    @PostMapping("/create")
//    public String createApp() {
//        return "Data Created successfully";
//    }
//
//    @PutMapping("/update")
//    public String updateApp() {
//        return "Data Updated successfully";
//    }
//    
//    @DeleteMapping("/delete")
//    public String deleteApp() {
//        return "Data Deleted successfully";
//    }
//}
