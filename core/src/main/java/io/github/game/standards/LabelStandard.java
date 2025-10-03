package io.github.game.standards;

import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import io.github.game.managers.Assets;
import io.github.game.managers.PathManager;

public class LabelStandard extends Label {

    public LabelStandard(CharSequence text) {
        super(text, Assets.get(PathManager.LABEL,Skin.class));
    }

}
