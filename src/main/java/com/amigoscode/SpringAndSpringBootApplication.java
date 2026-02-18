package com.amigoscode;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import java.util.List;
import java.util.Optional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@SpringBootApplication
public class SpringAndSpringBootApplication {

  public static void main(String[] args) {
    ConfigurableApplicationContext context =
        SpringApplication.run(SpringAndSpringBootApplication.class, args);

    String[] beanDefinitionNames = context.getBeanDefinitionNames();

    // for (String beanDefinitionName : beanDefinitionNames) {
    //   System.out.println(beanDefinitionName);
    // }
    System.out.println(beanDefinitionNames.length);
  }

  @Bean
  public String redBean() {
    return "Manchester united";
  }

  @Bean
  public String blueBean() {
    return "Chelsea";
  }

  @Bean
  CommandLineRunner ComRunner(String blueBean, String redBean, UserService userService) {
    return args -> {
      System.out.println("Helo from ComRunner");
      System.out.println(blueBean);
      System.out.println(redBean);
      System.out.println(userService.getUsers());
      System.out.println(userService.getUserbyId(1));
      System.out.println(userService.getUserbyId(4));
    };
  }

  record User(int id, String name) {}

  @Service
  public class UserService {

    public UserService() {
      System.out.println("UserService constructor");
    }

    @PostConstruct
    public void init() {
      System.out.println("Fill redis cache...");
    }

    @PreDestroy
    public void tearDown() {
      System.out.println("Clear redis cache...");
    }

    public List<User> getUsers() {
      return List.of(new User(1, "Edwin Alecho"), new User(2, "Edwin Alecho"));
    }

    public Optional<User> getUserbyId(int id) {
      return getUsers().stream().filter(u -> u.id == id).findFirst();
    }
  }
}
