package com.amazaing;

import java.util.Arrays;

public class Main {
    static void main() {
        String[] days = {"lunes", "martes", "miércoles", "jueves", "viernes", "sábado", "domingo"};
        System.out.println(days);
        System.out.println(Arrays.toString(days));
        System.out.println(days[0]);
        System.out.println(days[3]);
        System.out.println(days.length);
        System.out.println(days[days.length - 1]);
//        System.out.println(days[days.length]);  // Array Index Out Of Bounds Exception

        int subjectsNum = 5;
        String[] subjects = createSubjectsArray(subjectsNum);

        System.out.println(Arrays.toString(subjects));
    }

    public static String[] createSubjectsArray(int subjectsNum) {
        String[] subjects = new String[subjectsNum];
        subjects[0] = "Matemáticas";
        subjects[1] = "Lengua";
        subjects[2] = "Historia";
        subjects[3] = "Biología";
        subjects[4] = "Química";

        return subjects;
    }
}
