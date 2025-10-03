package io.github.game.entidades;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;

public class Carta extends Actor {
    private Palo palo;
    private Numero numero;
    private TextureRegion textureRegion;

    public Carta(Numero numero, Palo palo, TextureAtlas atlas){
        this.palo = palo;
        this.numero = numero;
        textureRegion = atlas.findRegion(numero.getNombre() + palo.getNombre());
    }

    public Numero getNumero() {
        return numero;
    }

    public Palo getPalo() {
        return palo;
    }
}
