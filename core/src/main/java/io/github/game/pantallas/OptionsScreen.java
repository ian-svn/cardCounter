package io.github.game.pantallas;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Cursor;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.ButtonGroup;
import io.github.game.standards.CheckBoxStandard;
import io.github.game.standards.LabelStandard;
import io.github.game.standards.TextButtonStandard;

public class OptionsScreen implements Screen {

    private final MyGame game;
    private Stage stage;

    private CheckBoxStandard boxPantallaCompleta;
    private CheckBoxStandard boxModoVentana;

    // Resolución lógica de tu juego (mundo interno)
    private static final int VIRTUAL_WIDTH = 1280;
    private static final int VIRTUAL_HEIGHT = 720;

    public OptionsScreen(MyGame game) {
        this.game = game;
    }

    @Override
    public void show(){
        // Usar SIEMPRE el viewport del juego
        stage = new Stage(game.getViewport());
        Gdx.input.setInputProcessor(stage);

        LabelStandard labelPantallCompleta = new LabelStandard("Pantalla Completa");
        LabelStandard labelModoVentana = new LabelStandard("Modo Ventana");

        Table table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        TextButtonStandard volverButton = new TextButtonStandard("Volver al Menu");
        volverButton.setClickListener(() -> game.setScreen(new MenuScreen(game)));

        boxPantallaCompleta = new CheckBoxStandard();
        boxModoVentana = new CheckBoxStandard();

        ButtonGroup<CheckBox> grupoCheckBoxes = new ButtonGroup<>();
        grupoCheckBoxes.add(boxPantallaCompleta, boxModoVentana);
        grupoCheckBoxes.setMaxCheckCount(1);
        grupoCheckBoxes.setMinCheckCount(0);

        // Estado inicial según modo actual
        if (Gdx.graphics.isFullscreen()) {
            boxPantallaCompleta.setChecked(true);
            boxPantallaCompleta.setDisabled(true);
            boxModoVentana.setDisabled(false);
        } else {
            boxModoVentana.setChecked(true);
            boxModoVentana.setDisabled(true);
            boxPantallaCompleta.setDisabled(false);
        }
        Gdx.graphics.setSystemCursor(Cursor.SystemCursor.Arrow);

        // Pantalla completa
        boxPantallaCompleta.setClickLister(() -> {
            if (boxPantallaCompleta.isChecked()) {
                Graphics.DisplayMode displayMode = Gdx.graphics.getDisplayMode();
                Gdx.graphics.setFullscreenMode(displayMode);

                // NO toques el viewport acá, resize() lo maneja
                boxPantallaCompleta.setDisabled(true);
                boxModoVentana.setDisabled(false);
            }
        });

        // Modo ventana
        boxModoVentana.setClickLister(() -> {
            if (boxModoVentana.isChecked()) {
                Gdx.graphics.setUndecorated(false);
                Gdx.graphics.setWindowedMode(VIRTUAL_WIDTH, VIRTUAL_HEIGHT);

                // NO toques el viewport acá, resize() lo maneja
                boxModoVentana.setDisabled(true);
                boxPantallaCompleta.setDisabled(false);
            }
        });

        table.add(labelPantallCompleta).pad(10);
        table.add(boxPantallaCompleta).pad(10);
        table.row();
        table.add(labelModoVentana).pad(10);
        table.add(boxModoVentana).pad(10);
        table.row();
        table.add(volverButton).pad(20);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        // Acá sí se actualiza el viewport automáticamente
        stage.getViewport().update(width, height, true);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() {
        stage.dispose();
    }
}
