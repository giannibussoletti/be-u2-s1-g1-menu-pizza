package gianni_bussoletti.be_u2_s1_g1_menu_pizza;

import gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities.Bevanda;
import gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities.Pizza;
import gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities.Topping;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class BeU2S1G1MenuPizzaApplication {

    public static void main(String[] args) {
        SpringApplication.run(BeU2S1G1MenuPizzaApplication.class, args);

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(BeU2S1G1MenuPizzaApplication.class);

        Pizza MargheritaFromContext = context.getBean("getPizzaMargherita", Pizza.class);
        Pizza HawaiiFromContext = context.getBean("getPizzaHawaiiana", Pizza.class);
        Pizza PizzaSalameFromContext = context.getBean("getPizzaSalame", Pizza.class);
        Topping FormaggioFromContext = context.getBean("getFormaggio", Topping.class);
        Topping ProsciuttoFromContext = context.getBean("getProsciutto", Topping.class);
        Topping CipolleFromContext = context.getBean("getCipolle", Topping.class);
        Topping AnanasFromContext = context.getBean("getAnanas", Topping.class);
        Topping SalameFromContext = context.getBean("getSalame", Topping.class);
        Bevanda LimonataFromContext = context.getBean("getLimonata", Bevanda.class);
        Bevanda AcquaFromContext = context.getBean("getAcqua", Bevanda.class);
        Bevanda VinoFromContext = context.getBean("getVino", Bevanda.class);

        List<Pizza> menuPizza = Arrays.asList(MargheritaFromContext, HawaiiFromContext, PizzaSalameFromContext);
        List<Topping> menuTopping = Arrays.asList(FormaggioFromContext, ProsciuttoFromContext, CipolleFromContext, AnanasFromContext, SalameFromContext);
        List<Bevanda> menuBevanda = Arrays.asList(LimonataFromContext, AcquaFromContext, VinoFromContext);

        System.out.println("Benvenuto, Questo è il nostro menù".toUpperCase());
        System.out.println("\nLe nostre Pizze".toUpperCase());
        menuPizza.forEach(System.out::println);
        System.out.println("\nI nostri topping".toUpperCase());
        menuTopping.forEach(System.out::println);
        System.out.println("\nLe nostre bevande".toUpperCase());
        menuBevanda.forEach(System.out::println);
    }

}
