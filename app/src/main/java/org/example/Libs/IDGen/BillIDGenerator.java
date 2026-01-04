package org.example.Libs.IDGen;

public class BillIDGenerator {
    private static long counter = 0; 

    public static String generate() {
        return String.format("BILL%d", ++counter);
    }
}
