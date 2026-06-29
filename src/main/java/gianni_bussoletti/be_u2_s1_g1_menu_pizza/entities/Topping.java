package gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Topping extends MenuPizzeria {
    private String toppingName;


    public Topping(double calorie, double prezzo, String toppingName) {
        super(calorie, prezzo);
        this.toppingName = toppingName;
    }

    @Override
    public String toString() {
        return "\n" + toppingName + super.toString();
    }
}
