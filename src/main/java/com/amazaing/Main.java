package com.amazaing;

public class Main {
    static void main() {
        int option = 5;

//        switch (option) {
//            case 1:
//                System.out.println("Has seleccionado Jugar");
//                break;
//            case 2:
//                System.out.println("Has seleccionado Opciones");
//                break;
//            case 3:
//                System.out.println("Has seleccionado Salir");
//                break;
//            default:
//                System.out.println("Opción no valida");
//        }

        String message = switch (option) {
            case 1 -> "Has Seleccionado Jugar";
            case 2 -> "Has Seleccionado Opciones";
            case 3 -> "Has Seleccionado Salir";
            default -> "Opción no válida";
        };

        System.out.println(message);
    }
}
