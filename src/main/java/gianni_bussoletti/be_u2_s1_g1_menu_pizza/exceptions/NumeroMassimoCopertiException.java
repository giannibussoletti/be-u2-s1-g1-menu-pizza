package gianni_bussoletti.be_u2_s1_g1_menu_pizza.exceptions;

public class NumeroMassimoCopertiException extends RuntimeException {
    public NumeroMassimoCopertiException(int numeroTavolo) {
        super("Il tavolo " + numeroTavolo + " non ha abbastanza posti");
    }
}
