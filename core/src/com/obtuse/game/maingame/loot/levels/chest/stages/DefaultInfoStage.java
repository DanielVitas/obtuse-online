package com.obtuse.game.maingame.loot.levels.chest.stages;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Array;
import com.obtuse.game.Fonts;
import com.obtuse.game.Obtuse;
import com.obtuse.game.buttons.GameButton;
import com.obtuse.game.gameobjects.UI.InfoBackground;
import com.obtuse.game.gameobjects.UI.info.GeneralInfoBackground;
import com.obtuse.game.gameobjects.items.AbilityOrb;
import com.obtuse.game.gameobjects.items.Equipment;
import com.obtuse.game.gameobjects.items.Item;
import com.obtuse.game.maingame.GameStage;
import com.obtuse.game.maingame.loot.LootLevel;

import static com.obtuse.game.Fonts.get;
import static com.obtuse.game.Obtuse.*;

public class DefaultInfoStage extends GameStage {
    public Array<Label> labels = new Array<Label>();
    private InfoBackground infoBackground;

    public DefaultInfoStage(Stage stage) {
        super(stage);
    }

    // A bordered tooltip next to the pointer (name + PP + description), instead of the old flat
    // description printed at the bottom of the screen.
    public void setup(Item item) {
        infoBackground = new GeneralInfoBackground();
        infoBackground.create(0, 0, w(0.42f), h(0.1f));
        add(infoBackground);

        Label name = new Label(item.getName(), Fonts.get("inventoryInfoTableTitle"));
        Label pp = null;
        if (item instanceof AbilityOrb)
            pp = new Label(((AbilityOrb) item).ability.pp + " PP", Fonts.get("inventoryInfoTableContent"));
        Label description = new Label(item.getDescription(), Fonts.get("inventoryInfoTableDescription"));
        infoBackground.buildTooltip(stage, name, pp, null, description);
        addLabel(name);
        if (pp != null)
            addLabel(pp);
        addLabel(description);
    }

    public void addLabel(Label label) {
        labels.add(label);
        add(label);
    }

    public void clearLabels() {
        for (Label label : labels)
            label.remove();
        labels.clear();
        if (infoBackground != null)
            infoBackground.remove();
        infoBackground = null;
    }

    @Deprecated
    public void labelAbove(GameButton button, Item item) {
        Label name = new Label(item.getName(), Fonts.get("fightInfoTable"));

        name.setWrap(true);
        name.pack();
        name.setWidth(w(0.2f));
        name.pack();
        name.setWidth(w(0.2f));

        name.setAlignment(Align.bottom);
        // One world unit is w(1) / cameraWidth screen pixels, both across and up, whatever the size and shape
        // of the screen. (The old formula left the ratio out of the item's height and added a fixed share of
        // the screen height, so on a wide screen the name sat on top of the item.)
        float unit = w(1) / cameraWidth;
        float gap = 0.25f * button.getHeight();   // space between the item and its name, in world units
        name.setPosition((button.getX() + button.getWidth() / 2) * unit - name.getWidth() / 2,
                (button.getY() + button.getHeight() + gap) * unit);
        add(name);
    }

    public void labelBelow(GameButton button, Item item) {
        Label name = new Label(item.getName(), Fonts.get("fightInfoTable"));
        name.setWidth(w(0.2f));
        name.setWrap(true);
        name.setAlignment(Align.top);
        // The same gap as in labelAbove, so a name under an item is as far from it as a name over an item.
        float unit = w(1) / cameraWidth;
        float gap = 0.25f * button.getHeight();
        name.setPosition((button.getX() + button.getWidth() / 2) * unit - name.getWidth() / 2,
                (button.getY() - gap) * unit - name.getHeight());
        add(name);
    }

    @Override
    protected void createLights() {

    }

    @Override
    protected void createEnvironment() {

    }
}
