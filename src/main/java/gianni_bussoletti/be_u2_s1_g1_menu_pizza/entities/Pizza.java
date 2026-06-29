package gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Pizza extends MenuPizzeria {
    private String ingredienti;
    private String name;

    public Pizza(String name, String ingredienti, double calorie, double prezzo) {
        super(calorie, prezzo);
        this.name = name;
        this.ingredienti = ingredienti;
    }

    @Override
    public String toString() {
        return "\nPizza " + name + ": " + ingredienti + super.toString();
    }
}
