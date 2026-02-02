package com.amazaing;

public class Main {
    static void main() {
//        for (int i = 0; i <= 10; i++) {
//            if (i == 4) break;
//
//            System.out.println(i);
//        }

        for (int i = 0; i <= 10; i++) {
            if (i % 2 == 0) {
                continue;
            }

            System.out.println(i);
        }
    }
}
