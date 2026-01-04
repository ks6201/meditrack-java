package org.example.Libs.IDGen;

public class AppointmentIDGenerator {
    private static long counter = 0; 

    public static String generate() {
        return String.format("APPMNT%d", ++counter);
    }
}
