import premier_lancement.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class CalculatorTest {

    @Test
    void testAddition() {
        int result = 2 + 3;
        assertEquals(5, result);
    }
    @Test
    void testAdditionWithCalculator() {
        Calculator calculator = new Calculator();
        int result = calculator.add(2, 3);
        assertEquals(5, result);
} 
    @Test
    void testAdditionWithNegativeNumbers() {
        Calculator calculator = new Calculator();
        int result = calculator.add(2, -3);
        boolean is_negatif = false;
        if (result < 0) {
           is_negatif = true;
        }

        assertTrue(is_negatif);
        
    }}