package com.prep;

import java.util.*;

public class FractionToDecimal {
    public static String vulgarToDecimal(long numerator, long denominator) throws Exception {
        if (denominator == 0) throw new Exception("Divide by zero");

        StringBuilder result = new StringBuilder();

        // Handle sign
        if ((numerator < 0) ^ (denominator < 0)) {
            result.append("-");
        }


        // Integer part
        result.append(numerator / denominator);
        long remainder = numerator % denominator;
        if (remainder == 0) return result.toString();

        result.append(".");

        // Map remainder -> position in result
        Map<Long, Integer> remainderPosition = new HashMap<>();
        StringBuilder fractionPart = new StringBuilder();

        while (remainder != 0) {
            if (remainderPosition.containsKey(remainder)) {
                // repeating found
                int repeatIndex = remainderPosition.get(remainder);
                fractionPart.insert(repeatIndex, "(");
                fractionPart.append(")");
                break;
            }
            remainderPosition.put(remainder, fractionPart.length());

            remainder *= 10;
            fractionPart.append(remainder / denominator);
            remainder %= denominator;
        }

        result.append(fractionPart.toString());
        return result.toString();
    }

    // Quick test
    public static void main(String[] args) throws Exception {
        boolean testsPassed = true;
        testsPassed &= vulgarToDecimal(1L, 2L).equals("0.5");
        testsPassed &= vulgarToDecimal(1L, 3L).equals("0.(3)");
        //testsPassed &= vulgarToDecimal(-1L, 3L).equals("-0.(3)");
        testsPassed &= vulgarToDecimal(1L, 6L).equals("0.1(6)");
        testsPassed &= vulgarToDecimal(1L, 11L).equals("0.(09)");

        System.out.println("All tests passed? " + testsPassed);
    }
}

