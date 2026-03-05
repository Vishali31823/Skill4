package klu.Skill4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        ApplicationContext context = new AnnotationConfigApplicationContext(App_Config.class);

        Student s = context.getBean(Student.class);

        System.out.println("Id: " + s.getId());
        System.out.println("Name: " + s.getName());
        System.out.println("Year: " + s.getYear());
        System.out.println("Course: " + s.getCourse());
    }
}
