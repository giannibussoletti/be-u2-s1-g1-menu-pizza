package gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Bevanda extends MenuPizzeria {
    private String nome;
    private double litri;
    private double tassoAlcolico;


    public Bevanda(double calorie, double prezzo, String nome, double litri, double tassoAlcolico) {
        super(calorie, prezzo);
        this.litri = litri;
        this.tassoAlcolico = tassoAlcolico;
        this.nome = nome;
    }

    public Bevanda(double calorie, double prezzo, String nome, double litri) {
        super(calorie, prezzo);
        this.litri = litri;
        this.nome = nome;

    }

    @Override
    public String toString() {
        return "\n" + nome + " (" + litri + "l - " + tassoAlcolico + "%)" + super.toString();
    }
}
