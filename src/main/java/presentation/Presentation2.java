package presentation;

import metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"dao","metier"})
public class Presentation2 {

    public static void main(String[] args) {

        // Activate the "dev" profile
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.getEnvironment().setActiveProfiles("dev");
        context.register(Presentation2.class);
        context.refresh();

        // retrieve the metier bean
        IMetier metier = context.getBean(IMetier.class);

        // execution and display result
        System.out.println("Result: " + metier.calcul());
    }
}
