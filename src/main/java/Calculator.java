
public class Calculator {


    public int add(int a, int b) {
         a= 12;
         b = 11;
        return a + b;
    }
    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("pas de de division par zéro !");
        }
        return a / b;
    }
}
