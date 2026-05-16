import java.math.BigInteger;

public class FactorialTask implements Task {

    private int number;

    public FactorialTask(int number) {
        this.number = number;
    }

    @Override
    public Object execute() {
        BigInteger result = BigInteger.ONE;

        for (int i = 2; i <= number; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }

        return result;
    }

    @Override
    public String toString() {
        return "FactorialTask: " + number + "!";
    }
}