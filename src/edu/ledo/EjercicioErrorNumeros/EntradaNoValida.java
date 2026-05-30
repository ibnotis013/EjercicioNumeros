package edu.ledo.EjercicioErrorNumeros;

public class EntradaNoValida extends RuntimeException {

    public EntradaNoValida(String mensaje) {
        System.err.println("EntradaNoValida");
        System.err.println(mensaje);
    }
}
