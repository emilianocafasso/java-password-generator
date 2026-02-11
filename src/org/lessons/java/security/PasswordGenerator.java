package org.lessons.java.security;

import java.util.Scanner;

public class PasswordGenerator {

    public static void main(String[] args) {

        String nome;
        String cognome;
        String colorePreferito;
        int giornoDiNascita;
        int meseDiNascita;
        int annoDiNascita;
        String password;

        Scanner input = new Scanner(System.in);

        System.out.println("Inserisci i dati... ");
        System.out.println("Nome: ");
        nome = input.nextLine();
        System.out.println("Cognome: ");
        cognome = input.nextLine();
        System.out.println("Colore preferito: ");
        colorePreferito = input.nextLine();
        System.out.println("Giorno di nascita: ");
        giornoDiNascita = input.nextInt();
        System.out.println("Mese di nascita: ");
        meseDiNascita = input.nextInt();
        System.out.println("Anno di nascita: ");
        annoDiNascita = input.nextInt();

        password = (nome + '-' + cognome + '-' + colorePreferito + '-'
                + (giornoDiNascita + meseDiNascita + annoDiNascita));

        System.out.println("La tua password è: " + password);

    }
}
