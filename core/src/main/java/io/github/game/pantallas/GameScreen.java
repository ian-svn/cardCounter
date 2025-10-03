package io.github.game.pantallas;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Cursor;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.TooltipManager;
import com.badlogic.gdx.utils.ScreenUtils;
import io.github.game.managers.Assets;
import io.github.game.managers.Audio.AudioManager;
import io.github.game.managers.PathManager;
import io.github.game.standards.LabelStandard;

public class GameScreen implements Screen {
    private final MyGame game;
    private final FastMenuScreen fm;

    private Stage stage;
    private TooltipManager tm;
    private LabelStandard labelPantallCompleta;

    public GameScreen(MyGame game) {

        this.game = game;

        stage = new Stage(game.getViewport());
        Gdx.input.setInputProcessor(stage);

        Image fondo = new Image(Assets.get(PathManager.GAME_BACKGROUND_TEXTURE, Texture.class));
        fondo.setSize(MyGame.ANCHO_PANTALLA, MyGame.ALTO_PANTALLA);
        stage.addActor(fondo);

        tm = new TooltipManager();
        tm.initialTime = 1f;
        tm.subsequentTime = 0.2f;
        tm.resetTime = 0f;
        tm.animations = false;
        tm.hideAll();
        tm.maxWidth = 200f;

        fm = new FastMenuScreen(game, this);

        labelPantallCompleta = new LabelStandard("Puntos: 0");
        labelPantallCompleta.setPosition(1000, 630);
        stage.addActor(labelPantallCompleta);

    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void render(float delta) {

        ScreenUtils.clear(0, 0, 0, 1);
        stage.act(delta);
        stage.draw();

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.setScreen(fm);
        }
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {
    }

    @Override
    public void dispose() {
        if (stage != null) stage.dispose();
        Gdx.graphics.setSystemCursor(Cursor.SystemCursor.Arrow);

        AudioManager.getControler().stopMusic();
    }
}
