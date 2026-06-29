package gianni_bussoletti.be_u2_s1_g1_menu_pizza.config;

import gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities.Bevanda;
import gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities.Pizza;
import gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities.Topping;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigClass {

    @Bean
    public Pizza getPizzaMargherita() {
        return new Pizza("Margherita", "pomodoro, formaggio", 1140, 4.99);
    }

    @Bean
    public Pizza getPizzaHawaiiana() {
        return new Pizza("Hawaiiana", "pomodoro, formaggio, prosciutto, ananas", 1024, 6.49);
    }

    @Bean
    public Pizza getPizzaSalame() {
        return new Pizza("col Salame", "pomodoro, formaggio,salame", 1160, 5.99);
    }

    @Bean
    public Topping getFormaggio() {
        return new Topping(92, 0.69, "Formaggio");
    }

    @Bean
    public Topping getProsciutto() {
        return new Topping(35, 0.99, "Prosciutto");
    }

    @Bean
    public Topping getCipolle() {
        return new Topping(22, 0.69, "Cipolle");
    }

    @Bean
    public Topping getAnanas() {
        return new Topping(24, 0.79, "Ananas");
    }

    @Bean
    public Topping getSalame() {
        return new Topping(86, 0.99, "Salame");
    }

    @Bean
    public Bevanda getLimonata() {
        return new Bevanda(128, 1.29, "Limonata", 0.33);
    }

    @Bean
    public Bevanda getAcqua() {
        return new Bevanda(0, 1.29, "Acqua", 0.5);
    }

    @Bean
    public Bevanda getVino() {
        return new Bevanda(607, 7.49, "Vino", 0.75, 13);
    }

//    @Bean
//    public Pizza getPizze(String ingredienti, double calorie, double prezzo) {
//        return new Pizza();
//    }
//
//    @Bean
//    public Bevanda getBevandeAnalcoliche(double calorie, double prezzo, String bevanda, double litri) {
//        return new Bevanda(calorie, prezzo, bevanda, litri);
//    }
//
//    @Bean
//    public Topping getTopping(double calorie, double prezzo, String topping) {
//        return new Topping(prezzo, calorie, topping);
//    }

}
