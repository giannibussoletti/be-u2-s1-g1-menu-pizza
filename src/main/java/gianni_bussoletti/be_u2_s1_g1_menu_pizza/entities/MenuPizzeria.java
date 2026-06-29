package gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public abstract class MenuPizzeria {
    private double calorie;
    private double prezzo;

    public MenuPizzeria(double calorie, double prezzo) {
        this.calorie = calorie;
        this.prezzo = prezzo;
    }

    @Override
    public String toString() {
        return "\ncalorie: " + calorie + " kcal" +
                "\nprezzo: " + prezzo + "€";
    }
}
