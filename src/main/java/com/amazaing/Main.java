package com.amazaing;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Main {
    static void main() {
//  BIG DECIMAL
        System.out.println(1.2 - 1.0);
        BigDecimal bd1 = new BigDecimal("0.215412341234");
        BigDecimal bd2 = new BigDecimal("1.012341234123");
        BigDecimal bd3 = new BigDecimal("1.012341234123");

        System.out.println(bd1.subtract(bd2));
        System.out.println(bd1.add(bd2));
        System.out.println(bd1.multiply(bd2));
        System.out.println(bd1.divide(bd2, RoundingMode.HALF_EVEN));
        System.out.println(bd1.setScale(2, RoundingMode.HALF_EVEN));
        System.out.println(bd1.compareTo(bd2));
        System.out.println(bd2.compareTo(bd1));
        System.out.println(bd2.compareTo(bd3));

        if (bd1.compareTo(bd2) > 0) System.out.println("bd1 es mayor que bd2");
        else if (bd1.compareTo(bd2) < 0) System.out.println("bd1 es menor que bd2");
        if (bd3.compareTo(bd2) == 0) System.out.println("bd3 es igual que bd2");
    }
}
