package com.amazaing;

public class Main {
    static void main() {
        int result1 = sum(10, 5);
        System.out.println(result1);

        int result2 = sum(1, 2, 3);
        System.out.println(result2);

        double result3 = sum(5.4, 2.2);
        System.out.println(result3);

        System.out.println(getUserInfo("María", 25));
        System.out.println(getUserInfo(30, "Alberto"));
    }

    public static int sum(int a, int b) {
        return a + b;
    }

    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    public static double sum(double a, double b) {
        return a + b;
    }

    public static String getUserInfo(String name, int age) {
        return name + " " + age;
    }

    public static String getUserInfo(int age, String name) {
        return age + " " + name;
    }
}
