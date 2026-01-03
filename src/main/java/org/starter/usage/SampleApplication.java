package org.starter.usage;

import com.example.autostarter.GreetingService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"org.starter.usage", "com.example.autostarter"})
public class SampleApplication {

    public static void main(String[] args) {
        ApplicationContext applicationContext = SpringApplication.run(SampleApplication.class, args);

        // Retrieve the greeting bean by name. We don't statically reference a type
        // here because the greeting API may come from an external starter.
        GreetingService greetingService = (GreetingService) applicationContext.getBean("greetingService");
        System.out.println("Greeting bean: " + greetingService.greet("Srikanth"));
        System.out.println("Greeting bean: " + greetingService.greet(null));
    }

}
