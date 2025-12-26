package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication(scanBasePackages = {"org.springboot.autostarter"})
public class SampleApplication {

    public static void main(String[] args) {
        ApplicationContext applicationContext = SpringApplication.run(SampleApplication.class, args);
        org.springboot.autostarter.GreetingService greetingService = applicationContext.getBean(org.springboot.autostarter.GreetingService.class);
        System.out.println(greetingService.greet("Developer"));
    }

}
