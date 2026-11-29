package org.example;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
  public static void main(String[] args) {
    // Spring IOC Container
    ApplicationContext applicationContext = new AnnotationConfigApplicationContext(ApplicationConfig.class);
    Car beanCar1 = applicationContext.getBean(Car.class);
    Car beanCar2 = applicationContext.getBean(Car.class);
    beanCar1.startCar();
    beanCar2.startCar();
    System.out.println(beanCar1.hashCode());
    System.out.println(beanCar2.hashCode());

  }

  // Three ways to configure the beans
  // XML based configuration
  // Java based configuratio
  // Annotation based bean configuration -> Spring boot
}
