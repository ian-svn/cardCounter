package io.github.game.entidades;

public enum Numero {
    UNO("1"), DOS("2"), TRES("3"), CUATRO("4"), CINCO("5"), SEIS("6"),
    SIETE("7"), OCHO("8"), NUEVE("9"), DIEZ("D"), JOTA("J"), REINA("Q"), REY("R");

    Numero(String nombre){
        this.nombre = nombre;
    }

    private String nombre;

    public String getNombre() {
        return nombre;
    }
}
