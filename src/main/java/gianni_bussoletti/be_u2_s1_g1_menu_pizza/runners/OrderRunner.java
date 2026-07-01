package gianni_bussoletti.be_u2_s1_g1_menu_pizza.runners;

import gianni_bussoletti.be_u2_s1_g1_menu_pizza.BeU2S1G1MenuPizzaApplication;
import gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities.*;
import gianni_bussoletti.be_u2_s1_g1_menu_pizza.exceptions.NumeroMassimoCopertiException;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class OrderRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(BeU2S1G1MenuPizzaApplication.class);

        PrintMenu pM = ctx.getBean(PrintMenu.class);
        pM.print();

        Tavolo tavolo1 = ctx.getBean("getTavolo1", Tavolo.class);

        SingoloOrdine ordine1 = new SingoloOrdine();
        try {
            ordine1 = new SingoloOrdine(4, tavolo1);
        } catch (NumeroMassimoCopertiException e) {
            System.out.println(e.getMessage());
        }

        ordine1.addOrdine(ctx.getBean("getLimonata", Bevanda.class));
        ordine1.addOrdine(ctx.getBean("getVino", Bevanda.class));
        ordine1.addOrdine(ctx.getBean("getAcqua", Bevanda.class));
        ordine1.addOrdine(ctx.getBean("getPizzaMargherita", Pizza.class));
        ordine1.addOrdine(ctx.getBean("getPizzaSalame", Pizza.class));

        ordine1.stampaOrdine();
        System.out.println(ordine1.totaleOrdine() + "€ totale di cui: " + (ordine1.getNumeroCoperti() * tavolo1.getCostoCoperto()) + "€ di coperto");

    }
}
