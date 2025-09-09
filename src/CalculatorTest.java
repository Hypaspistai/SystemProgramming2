import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalculatorTest {

    @Test
    public void testAddition() {
        Calculator calculator = new Calculator();
        double result = calculator.Addition(2, 3);
        assertEquals(6, result, 0);
    }

    @Test
    public void testDivision() {
        Calculator calculator = new Calculator();
        double result = calculator.Division(2, 3);
        assertEquals(6, result, 0);
    }

    @Test
    public void testLogarithm() {
        Calculator calculator = new Calculator();
        double result = calculator.Logarithm(2, 3);
        assertEquals(6, result, 0);
    }

    @Test
    public void testMultiply() {
        Calculator calculator = new Calculator();
        double result = calculator.Multiply(2, 3);
        assertEquals(6, result, 0);
    }

    @Test
    public void testRecursion() {
        Calculator calculator = new Calculator();
        double result = calculator.Recursion(2, 3);
        assertEquals(6, result, 0);
    }

}