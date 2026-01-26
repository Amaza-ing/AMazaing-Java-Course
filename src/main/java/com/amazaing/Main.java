package com.amazaing;

public class Main {
    static void main() {
//        int score = 95;
//
//        if (score >= 90) {
//            System.out.println("Sobresaliente");
//        } else if (score >= 80) {
//            System.out.println("Notable alto");
//        } else if (score >= 70) {
//            System.out.println("Notable bajo");
//        } else if (score >= 50) {
//            System.out.println("Aprobado");
//        } else {
//            System.out.println("Has suspendido!");
//        }

        int age = 20;
        boolean hasId = true;

//        if (age >= 18 && hasId) {
//            System.out.println("Eres bienvenido");
//        } else {
//            System.out.println("No puedes pasar");
//        }

        boolean isVip = true;
        boolean hasInvitation = false;

//        if (isVip || hasInvitation) {
//            System.out.println("Puedes Pasar");
//        }

        boolean isBlocked = false;

//        if (!isBlocked) {
//            System.out.println("Puedes pasar");
//        }

        boolean isOlder = age >= 18;
        boolean isInvited = isVip || hasInvitation;
        boolean canPass = isOlder && isInvited && !isBlocked;

        if (canPass) {
            System.out.println("Puedes pasar");
        }
    }
}
