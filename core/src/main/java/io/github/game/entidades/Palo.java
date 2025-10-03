package io.github.game.entidades;

public enum Palo {
    CORAZON("C"), ESPADA("E"), TREBOL("T"), DIAMANTE("D");

    Palo(String nombre){
        this.nombre = nombre;
    }

    private String nombre;

    public String getNombre() {
        return nombre;
    }
}
