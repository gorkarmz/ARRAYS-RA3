/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.recura3;

import java.util.Scanner;

/**
 *
 * @author gorka
 */
public class Recura3 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        char[][] hotel = new char[4][6];

        inicializarHotel(hotel);

        int opcion;

        do {
            System.out.println(" MENU HOTEL");
            System.out.println("1. Check-in");
            System.out.println("2. Check-out");
            System.out.println("3. Mostrar estado");
            System.out.println("4. Habitaciones vacías");
            System.out.println("5. Salir");
            System.out.print("Elige opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    checkIn(hotel);
                    break;
                case 2:
                    checkOut(hotel);
                    break;
                case 3:
                    mostrarEstado(hotel);
                    break;
                case 4:
                    habitacionesVacias(hotel);
                    break;
            }

        } while (opcion != 5);
    }

    public static void inicializarHotel(char[][] hotel) {
        for (int i = 0; i < hotel.length; i++) {
            for (int j = 0; j < hotel[i].length; j++) {
                hotel[i][j] = 'v';  
            }
        }
    }

    public static int pedirPlanta() {
        int planta;
        do {
            System.out.print("Introduce planta (1-4): ");
            planta = sc.nextInt();
        } while (planta < 1 || planta > 4);
        return planta - 1;
    }

    public static int pedirHabitacion() {
        int hab;
        do {
            System.out.print("Introduce habitación (1-6): ");
            hab = sc.nextInt();
        } while (hab < 1 || hab > 6);
        return hab - 1;
    }

    public static void checkIn(char[][] hotel) {
        int p = pedirPlanta();
        int h = pedirHabitacion();

        if (hotel[p][h] == 'v') {
            hotel[p][h] = 'o';
            System.out.println("Check-in realizado. Habitación " + (h + 1)
                    + " de la planta " + (p + 1) + " ahora está ocupada");
        } else {
            System.out.println("La habitación ya está ocupada");
        }
    }

    public static void checkOut(char[][] hotel) {
        int p = pedirPlanta();
        int h = pedirHabitacion();

        if (hotel[p][h] == 'o') {
            hotel[p][h] = 'v';
            System.out.println("Check-out realizado. Habitación " + (h + 1)
                    + " de la planta " + (p + 1) + " ahora está vacía");
        } else {
            System.out.println("La habitación ya estaba vacía");
        }
    }

    public static void mostrarEstado(char[][] hotel) {
        for (int i = 0; i < hotel.length; i++) {
            System.out.print("Planta " + (i + 1) + ": ");
            for (int j = 0; j < hotel[i].length; j++) {
                System.out.print(hotel[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void habitacionesVacias(char[][] hotel) {
        int p = pedirPlanta();
        int libres = 0;

        for (int j = 0; j < hotel[p].length; j++) {
            if (hotel[p][j] == 'v') {
                libres++;
            }
        }

        System.out.println("Habitaciones vacías en planta " + (p + 1) + ": " + libres);
    }
}
