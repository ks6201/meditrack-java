package org.example.Libs.IDGen;

public class DoctorIDGenerator {
    private static long counter = 0; 

    public static String generate() {
        return String.format("DOCTOR%d", ++counter);
    }
}
