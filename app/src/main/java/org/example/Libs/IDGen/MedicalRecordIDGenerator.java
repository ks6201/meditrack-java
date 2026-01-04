package org.example.Libs.IDGen;

public class MedicalRecordIDGenerator {
    private static long counter = 0; 

    public static String generate() {
        return String.format("MEDREC%d", ++counter);
    }
}
