package org.example;

/**
 * Provides number conversion and arithmetic operations used by the UI.
 *
 * <p>This service is stateless and exposes only static helper methods.
 */
@ProjectInfo(author = "Student", version = "1.0")
public class NumberService {

    /**
     * Performs the requested arithmetic operation on two integers.
     *
     * @param a the first operand
     * @param b the second operand
     * @param op the operation to perform
     * @return the arithmetic result
     */
    public static int calculate(int a, int b, Operation op) {

        switch (op) {
            case ADD:
                return a + b;
            case SUBTRACT:
                return a - b;
            case MULTIPLY:
                return a * b;
            case DIVIDE:
                return a / b;
            default:
                return 0;
        }
    }

    /**
     * Converts an integer to its binary string representation.
     *
     * @param n the integer to convert
     * @return the binary representation of {@code n}
     */
    public static String binary(int n) {
        return Integer.toBinaryString(n);
    }

    /**
     * Computes the two's complement binary string for an integer.
     *
     * @param n the integer to convert
     * @return the two's complement representation of {@code n}
     */
    public static String twosComplement(int n) {
        return Integer.toBinaryString(~n + 1);
    }
}