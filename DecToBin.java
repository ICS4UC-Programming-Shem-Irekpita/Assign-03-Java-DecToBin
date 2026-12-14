/*
 * Created by: Shem Irekpita
 * Created on: Dec 2026
 * This program converts decimal numbers to binary, displayed in
 * bytes, using recursion.
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Converts decimal numbers to binary using recursion.
 */
final class DecToBin {

    /** Number of bits in a byte. */
    private static final int BYTE_SIZE = 8;

    /** Number of bits in a nibble (half a byte). */
    private static final int NIBBLE_SIZE = 4;

    /** The base of the binary system. */
    private static final int BASE = 2;

    /**
     * Prevent instantiation.
     *
     * @throws IllegalStateException if called
     */
    private DecToBin() {
        throw new IllegalStateException("Cannot be instantiated");
    }

    /**
     * Converts a decimal number to a binary string shown in bytes.
     *
     * @param decNumber the decimal number
     * @return the binary string, or an error message
     */
    public static String decToBin(final int decNumber) {
        final String result;
        if (decNumber < 0) {
            result = "Error: negative number";
        } else {
            result = groupBits(padToByte(rawBinary(decNumber)));
        }
        return result;
    }

    /**
     * Recursively builds the binary string of a number.
     *
     * @param number the non-negative number
     * @return the binary digits with no padding
     */
    private static String rawBinary(final int number) {
        final String result;
        if (number < BASE) {
            result = String.valueOf(number);
        } else {
            result = rawBinary(number / BASE) + (number % BASE);
        }
        return result;
    }

    /**
     * Recursively adds leading zeros until the length is a multiple of 8.
     *
     * @param bits the binary string
     * @return the padded binary string
     */
    private static String padToByte(final String bits) {
        final String result;
        if (bits.length() % BYTE_SIZE == 0) {
            result = bits;
        } else {
            result = padToByte("0" + bits);
        }
        return result;
    }

    /**
     * Recursively inserts a space between every group of 4 bits.
     *
     * @param bits the binary string
     * @return the grouped binary string
     */
    private static String groupBits(final String bits) {
        final String result;
        if (bits.length() <= NIBBLE_SIZE) {
            result = bits;
        } else {
            final int split = bits.length() - NIBBLE_SIZE;
            result = groupBits(bits.substring(0, split)) + " "
                + bits.substring(split);
        }
        return result;
    }

    /**
     * Reads numbers from input.txt and writes results to output.txt.
     *
     * @param args unused
     */
    public static void main(final String[] args) {
        try (Scanner input = new Scanner(new File("input.txt"));
             FileWriter output = new FileWriter("output.txt")) {
            while (input.hasNextLine()) {
                final String line = input.nextLine().trim();
                String result;
                try {
                    result = decToBin(Integer.parseInt(line));
                } catch (NumberFormatException exception) {
                    result = "Error: not a whole number";
                }
                System.out.println(result);
                output.write(result + "\n");
            }
        } catch (FileNotFoundException exception) {
            System.out.println("input.txt was not found.");
        } catch (IOException exception) {
            System.out.println("Could not write output.txt.");
        }
    }
}
