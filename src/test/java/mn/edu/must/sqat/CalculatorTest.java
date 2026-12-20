package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    // TODO (PR #1): multiply, divide-ын тестүүд нэмэх
    //   - divide(10, 2) == 5
    //   - divide(x, 0) -> IllegalArgumentException (assertThrows)
        @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(20, calc.multiply(4, 5));
    }

    @Test
    @DisplayName("multiply: сөрөг тоо")
    void multiplyNegative() {
        assertEquals(-15, calc.multiply(3, -5));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(10, 0));
    }

    @Test
    @DisplayName("divide: энгийн хуваалт")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: сөрөг тоо")
    void divideNegative() {
        assertEquals(-3, calc.divide(15, -5));
    }

    @Test
    @DisplayName("divide: тэгээр хуваах")
    void divideByZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.divide(10, 0));
    }
    @Test
    @DisplayName("divide: бутархай үр дүнг бүхэл тоонд тайрах")
     void divideTruncatesTowardZero() {
    assertEquals(-3, calc.divide(-7, 2));
    }
    @Test
    void testPercentOf() {
        assertEquals(25.0, calc.percentOf(25, 100));
    }

    @Test
    void testPercentOfAnotherValue() {
        assertEquals(25.0, calc.percentOf(50, 200));
    }

    @Test
    void testPercentOfByZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.percentOf(10, 0));
    }
}
