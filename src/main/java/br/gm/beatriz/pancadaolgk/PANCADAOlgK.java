/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package br.gm.beatriz.pancadaolgk;

import java.util.Scanner;

/**
 *
 * @author DIGM1A
 */
public class PANCADAOlgK {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Scanner teclado = new Scanner(System.in);

        int dia;

        System.out.println("digite um dia da semana");
        dia = (int) teclado.nextDouble();

        if (dia == 1) {
            System.out.println("DOMINGO");
        }
        if (dia == 2) {
            System.out.println("SEGUNDA");
        }
        if (dia == 3) {
            System.out.println("TERÇA");
        }
        if (dia == 4) {
            System.out.println("QUARTA");
        }
        if (dia == 5) {
            System.out.println("QUINTA");
        }
        if (dia == 6) {
            System.out.println("SEXTA");
        }
        if (dia == 7) {
            System.out.println("SABADO");
        }
    }
}
