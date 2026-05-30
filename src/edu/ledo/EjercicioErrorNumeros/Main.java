package edu.ledo.EjercicioErrorNumeros;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class Main {

    static void main() {

        ArrayList<Integer> salidos = generarAleatorios();


        boolean flag = true;

        while (flag) {

            mostrarMenu();
            int opcion=leerOpcion();
            switch (opcion) {
                case 1:
                    ArrayList<Integer> numerosPares = mostrarNumerosPares(salidos);
                    System.out.println(numerosPares);
                    System.out.println(mapaNumerosVeces(numerosPares));
                    break;

                case 2:
                    ArrayList<Integer> numerosImpares = mostrarNumerosImpares(salidos);
                    System.out.println(numerosImpares);
                    System.out.println(mapaNumerosVeces(numerosImpares));
                    break;

                case 3:
                    ArrayList<Integer> numerosPrimos = detectarNumeroPrimo(salidos);
                    System.out.println(numerosPrimos);
                    System.out.println(mapaNumerosVeces(numerosPrimos));
                    break;


                case 4:
                    ArrayList<Integer> listaCompleta = crearLista0a100();
                    ArrayList<Integer> numerosNoGenerados = eliminarNumerosSalidos(salidos, listaCompleta);
                    System.out.println(numerosNoGenerados);
                    break;

                case 5:

                    flag = false;
                    break;

            }


        }


    }

    public static void mostrarMenu() {
        System.out.println("introduce un numero: ");
        System.out.println("1. ver pares ");
        System.out.println("2. ver impares ");
        System.out.println("3. ver primos");
        System.out.println("4. ver numeros que no salieron");
        System.out.println("5. salir");
    }


    public static ArrayList<Integer> generarAleatorios() {
        Random aleatorio = new Random();
        ArrayList<Integer> salidos = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            int numero = aleatorio.nextInt(101);
            salidos.add(numero);
        }
        return salidos;
    }

    public static ArrayList<Integer> mostrarNumerosPares(ArrayList<Integer> salidos) {
        ArrayList<Integer> numerosPares = new ArrayList<>();
        for (Integer numero : salidos) {
            if (numero % 2 == 0) {
                numerosPares.add(numero);
            }
        }
        return numerosPares;
    }

    public static ArrayList<Integer> mostrarNumerosImpares(ArrayList<Integer> salidos) {
        ArrayList<Integer> numerosImpares = new ArrayList<>();
        for (Integer numero : salidos) {
            if (!(numero % 2 == 0)) {
                numerosImpares.add(numero);
            }
        }
        return numerosImpares;
    }


    public static ArrayList<Integer> detectarNumeroPrimo(ArrayList<Integer> salidos) {
        ArrayList<Integer> numerosPrimos = new ArrayList<>();
        for (Integer numero : salidos) {
            int divisores = 0;
            //detectar numeros primos
            for (int i = numero; i > 0; i--) {
                if (numero % i == 0) {
                    divisores++;
                }
            }
            if (divisores == 2) {
                numerosPrimos.add(numero);
            }

        }
        return numerosPrimos;
    }

    public static ArrayList<Integer> crearLista0a100() {
        ArrayList<Integer> listaNumeros = new ArrayList<>();
        for (int i = 0; i <= 100; i++) {
            listaNumeros.add(i);
        }
        return listaNumeros;
    }

    public static ArrayList<Integer> eliminarNumerosSalidos(ArrayList<Integer> salidos, ArrayList<Integer> numerosTodos) {

        for (Integer numero : salidos) {
            if (numerosTodos.contains(numero)) {
                numerosTodos.remove(numero);
            }
        }
        return numerosTodos;
    }

    public static ArrayList<Integer> eliminarNumerosSalidos2(ArrayList<Integer> salidos) {
        ArrayList<Integer> noSalidos = new ArrayList<>();

        for (int i = 0; i <= 100; i++) {
            if (!salidos.contains(i)) {
                noSalidos.add(i);
            }
        }
        return noSalidos;
    }


    public static HashMap<Integer, Integer> mapaNumerosVeces(ArrayList<Integer> numeros) {

        HashMap<Integer, Integer> mapaNumerosVeces = new HashMap<>();
        for (Integer numero : numeros) {
            if (!mapaNumerosVeces.containsKey(numero)) {
                mapaNumerosVeces.put(numero, 1);
            } else {
                mapaNumerosVeces.put(numero, mapaNumerosVeces.get(numero) + 1);
            }
        }
        return mapaNumerosVeces;
    }

    public static int leerOpcion(){
        Scanner sc = new Scanner(System.in);
        int opcion=0;

        String entrada = sc.nextLine();
        try {
            if (entrada.isBlank()) {
                throw new EntradaNoValida("la entrada no puede estar vacia");
            }
            opcion=Integer.parseInt(entrada);

            if(opcion<=0 || opcion>5){
                throw new EntradaNoValida("intento de introduccion de numero no valido");
            }

        }
        catch (EntradaNoValida e) {
            e.getMessage();
        }
        catch (NumberFormatException e) {
            System.err.println("no puedes meter caracteres que no sean numeros");
        }
        return opcion;
    }

}
