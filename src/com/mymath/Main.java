/**
 *  Java program to demonstrate BigInteger class.
 */

package com.mymath;

import java.math.BigInteger;

/**
 *  Main class.
 */
public class Main {

    // Entry point for JVM.
    public static void main(String[] args) {

        // Creating a value to store number for computing factorial.
        BigInteger number = new BigInteger("123");

        // Creating a variable to store factorial.
        BigInteger resultNumber = new BigInteger("1");

        // Iterating through all numbers from 1 to 123.
        for (int i = 1; i <= number.intValue(); i++) {

            BigInteger currentNumber = new BigInteger(i + "");
            resultNumber = resultNumber.multiply(currentNumber);

        }

        // Printing the result of computing the factorial to console.
        System.out.println(resultNumber); // Output: 1214630436702532967576624324188129585545421708848338231532891816
        // 1829235892362167668831156960612640202170735835221294047782591091570411651472186029519906261646730733907419
        // 814952960000000000000000000000000000

    }
}