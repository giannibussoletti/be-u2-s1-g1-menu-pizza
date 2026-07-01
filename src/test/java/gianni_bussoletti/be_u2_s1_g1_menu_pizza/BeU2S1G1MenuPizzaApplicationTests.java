package gianni_bussoletti.be_u2_s1_g1_menu_pizza;

import gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities.SingoloOrdine;
import gianni_bussoletti.be_u2_s1_g1_menu_pizza.entities.Tavolo;
import gianni_bussoletti.be_u2_s1_g1_menu_pizza.exceptions.NumeroMassimoCopertiException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertThrows;

//import static org.junit.jupiter.api.Assertions.assertThrows;
@SpringBootTest
class BeU2S1G1MenuPizzaApplicationTests {

    AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(BeU2S1G1MenuPizzaApplication.class);

    //    @Test
//    @DisplayName("Test")
//    void test() {
//
//        System.out.println("TEST 1");
//    }
//
//    @Test
//    @DisplayName("Test")
//    void test() {
//        System.out.println("TEST 2");
//    }
//
//    @Test
//    @DisplayName("Test")
//    void test() {
//        System.out.println("TEST 3");
//    }
//
//    @Test
//    @DisplayName("Test")
//    void test() {
//        System.out.println("TEST 4");
//    }
//
//    @Test
//    @DisplayName("Test")
//    void test() {
//        System.out.println("TEST 5");
//    }


    @ParameterizedTest
    @DisplayName("Throw exception se numero coperti superiori a numero coperti massimo")
    @ValueSource(ints = {11, 22, 4, 7, 5, 20})
    void testExceptionNumeroPosti(int numeroCoperti) {
        Tavolo tavolo1 = ctx.getBean("getTavolo1", Tavolo.class);
        System.out.println("TEST 5");
        assertThrows(NumeroMassimoCopertiException.class, () -> new SingoloOrdine(numeroCoperti, tavolo1));

    }

}
