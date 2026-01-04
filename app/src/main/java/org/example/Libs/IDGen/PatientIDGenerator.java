package org.example.Libs.IDGen;

public class PatientIDGenerator {
    private static long counter = 0; 

    public static String generate() {
        return String.format("PATIENT%d", ++counter);
    }
}
