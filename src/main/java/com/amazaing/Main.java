package com.amazaing;

public class Main {
    static void main() {
        for (int i = 100; i >= 0; i--) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        int counter = 0;

        while(counter <= 100) {
            System.out.println(counter);
            counter += 5;
        }

        counter = 0;
        do {
            System.out.println(counter);
            counter++;
        } while (counter <= 10);
    }
}
