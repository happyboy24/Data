package dsa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LinearRegressionTest {
    LinearRegression linearRegression;
    @BeforeEach
    void setUp() {
        int[] y = {40, 55, 65, 80};
        int[] x = {1, 2, 3, 4};
        linearRegression = new LinearRegression(4, y, x);
    }

    @Test
    void testObjectCreation() {
        assertNotNull(linearRegression);

    }

    @Test
    void testGetNumberOfDataPoints(){
        assertEquals(4,linearRegression.getNumberOfDataPoint());
    }

    @Test
    void testValuesOfY(){
        int[] y = {40, 55, 65, 80};
        assertArrayEquals(y, linearRegression.getNumberOfY());
    }

    @Test
    void testValuesOfX(){
        int[] x = {1, 2, 3, 4};
        assertArrayEquals(x, linearRegression.getNumberOfX());
    }

    @Test
    void testProductOfValuesOfYAndX(){
        assertArrayEquals(new int[]{40, 110, 195, 320}, linearRegression.calculateProductOfXAndY());

    }

    @Test
    void testProductOfValuesOfXAndX(){
        assertArrayEquals(new int[]{1, 4, 9, 16}, linearRegression.calculateProductOfXAndX());
    }

    @Test
    void testSumOfX(){
        assertEquals(10,linearRegression.sumOfX());
    }

    @Test
    void testSumOfY(){
        assertEquals(240, linearRegression.sumOfY());
    }

    @Test
   void testSumOfXAndY(){
        assertEquals(665, linearRegression.sumOfXY());
    }

    @Test
    void testSumOfXAndX(){
        assertEquals(30, linearRegression.sumOfXX());
    }
}