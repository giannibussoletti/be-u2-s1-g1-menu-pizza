package gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Bevanda extends MenuPizzeria {
    private String bevanda;
    private double litri;
    private double tassoAlcolico;


    public Bevanda(double calorie, double prezzo, String bevanda, double litri, double tassoAlcolico) {
        super(calorie, prezzo);
        this.bevanda = bevanda;
        this.litri = litri;
        this.tassoAlcolico = tassoAlcolico;
    }

    public Bevanda(double calorie, double prezzo, String bevanda, double litri) {
        super(calorie, prezzo);
        this.bevanda = bevanda;
        this.litri = litri;

    }

    @Override
    public String toString() {
        return "\n" + bevanda + " " + litri + "l - " +
                tassoAlcolico + "%" +
                super.toString();
    }
}
