package gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities;

import gianni_bussoletti.be_u2_s1_g1_menu_pizza.enums.StatoOrdine;
import gianni_bussoletti.be_u2_s1_g1_menu_pizza.exceptions.NumeroMassimoCopertiException;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@NoArgsConstructor
public class SingoloOrdine {

    private List<MenuPizzeria> menuPizzeria;
    private int numeroOrdine;
    private StatoOrdine statoOrdine;
    private int numeroCoperti;
    private LocalTime oraAcquisizione;
    private Tavolo tavolo;

    public SingoloOrdine(int numeroCoperti, Tavolo tavolo) {
        Random r = new Random();
        this.tavolo = tavolo;

        if (numeroCoperti > this.tavolo.getNumeroCopertiMassimo()) {
            throw new NumeroMassimoCopertiException(this.tavolo.getNumeroTavolo());
        }
        this.numeroOrdine = r.nextInt(100, 10000);
        this.menuPizzeria = new ArrayList<>();
        this.numeroCoperti = numeroCoperti;
        this.oraAcquisizione = LocalTime.now();
        this.statoOrdine = StatoOrdine.IN_CORSO;
    }

    public double totaleOrdine() {
        return this.menuPizzeria.stream().mapToDouble(MenuPizzeria::getPrezzo).sum() + (this.tavolo.getCostoCoperto() + this.getNumeroCoperti());
    }

    public void addOrdine(MenuPizzeria ordine) {
        this.menuPizzeria.add(ordine);
    }

    public void stampaOrdine() {
        System.out.println("Numero Ordine: " + this.numeroOrdine);
        System.out.println("Totale coperti: " + this.numeroCoperti);
        System.out.println("Ordinato alle: " + this.oraAcquisizione.getHour() + ":" + this.oraAcquisizione.getMinute());
        System.out.println("Tavolo numero: " + this.tavolo.getNumeroTavolo());
        System.out.println("Ordinazione nel dettaglio:");
        this.menuPizzeria.forEach(System.out::println);
    }


}
