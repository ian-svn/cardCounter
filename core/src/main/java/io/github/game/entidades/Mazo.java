package io.github.game.entidades;
import com.badlogic.gdx.scenes.scene2d.Actor;

import java.util.ArrayList;
import java.util.List;

public class Mazo extends Actor {

    private List<Carta> cartas;

    public Mazo() {
        cartas = new ArrayList<>();

        for(int i = 0; i < cartas.size() ; i++){
            
        }
    }

    @Override
    public void act(float delta) {
        super.act(delta);
    }
}
