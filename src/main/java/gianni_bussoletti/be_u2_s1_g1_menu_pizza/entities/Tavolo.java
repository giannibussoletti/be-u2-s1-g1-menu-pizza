package gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities;

import gianni_bussoletti.be_u2_s1_g1_menu_pizza.enums.StatoTavolo;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Tavolo {
    private int numeroTavolo;
    private int numeroCopertiMassimo;
    private StatoTavolo statoTavolo;
    private double costoCoperto;

    
    @Override
    public String toString() {
        return
                "\nNumero Tavolo:" + numeroTavolo + "\nCosto Coperto:" + costoCoperto;

    }

}
