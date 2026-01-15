package dsa;

public class LinearRegression {
    private final int numberOfDataPoints;
    private int[] y;
    private int[] x;
    private final int[] productXY;
    private final int[] productXX;

    public LinearRegression(int numberOfDataPoints, int[] y, int[] x) {
        this.numberOfDataPoints = numberOfDataPoints;
        this.y = y;
        this.x = x;
        this.productXY = new int[numberOfDataPoints];
        this.productXX = new int[numberOfDataPoints];
    }

    public int getNumberOfDataPoint() {
        return numberOfDataPoints;
    }

    public int[] getNumberOfY() {
        return y;
    }

    public int[] getNumberOfX() {
        return x;
    }

    public int[] calculateProductOfXAndY() {
        for (int i = 0; i < numberOfDataPoints; i++) {
            productXY[i] = x[i] * y[i];
        }
        return productXY;
    }

    public int[] calculateProductOfXAndX() {
        for (int i = 0; i < numberOfDataPoints; i++) {
            productXX[i] = x[i] * x[i];
        }
        return productXX;
    }

    public int sumOfX() {
        int sum = 0;
        for (int i = 0; i < numberOfDataPoints; i++) {
            sum += x[i];
        }
        return sum;
    }

    public int sumOfY() {
        int sum = 0;
        for (int i = 0; i < numberOfDataPoints; i++) {
            sum += y[i];
        }
        return sum;
    }

    public int sumOfXY() {
        calculateProductOfXAndY();
        int sum = 0;
        for (int i = 0; i < numberOfDataPoints; i++) {
            sum += productXY[i];
        }
        return sum;
    }

    public int sumOfXX() {
        calculateProductOfXAndX();
        int sum = 0;
        for (int i = 0; i < numberOfDataPoints; i++) {
            sum += productXX[i];
        }
        return sum;
    }
}