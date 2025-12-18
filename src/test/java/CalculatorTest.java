import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {

    @Test
    void add_shouldReturnSum() {
        Calculator calc = new Calculator();
        int result = calc.add(2, 3);
        assertEquals(5, result);
    }

    @Test
    void sub_shouldReturnDifference() {
        Calculator calc = new Calculator();
        int result = calc.sub(5, 2);
        assertEquals(3, result);
    }
}