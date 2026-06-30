package gianni_bussoletti.be_u2_s1_g1_menu_pizza;

import gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities.PrintMenu;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class BeU2S1G1MenuPizzaApplication {

    public static void main(String[] args) {
        SpringApplication.run(BeU2S1G1MenuPizzaApplication.class, args);

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(BeU2S1G1MenuPizzaApplication.class);

        PrintMenu pM = context.getBean("printMenu", PrintMenu.class);

        pM.print();
    }

}
