package com.obtuse.game.screens;

import com.obtuse.game.gameobjects.items.Choice;
import com.obtuse.game.maingame.fight.Fight;
import com.obtuse.game.maingame.fight.FightGame;
import com.obtuse.game.maingame.loot.LootGame;

public class FightScreen extends MyScreen {

    public FightScreen(String name) {
        super(name);
        addStage(); // fight stage
        addStage(); // info stage
        for (int i = 0; i <= 1; i++)
            fixCamera(i);
        gameGame = new FightGame(this);
    }

    @Override
    public void dialog(Dialog someDialog) {

    }

    public void generateFight(Fight fight) {
        resetStages();
        ((FightGame) gameGame).setup(fight);
    }

    // The turn order (the row of profiles) lives on stage 0, under the fighters of stage 1, so that the duel
    // zoom of camera 1 does not move it. A tall fighter in a top slot therefore covered it. It is drawn once
    // more here, right after the fighters and before the info stage, so it always ends up on top of them.
    private com.badlogic.gdx.graphics.g2d.SpriteBatch profileBatch;

    @Override
    protected void afterStageDrawn(int index) {
        if (index != 1)
            return;
        if (profileBatch == null)
            profileBatch = new com.badlogic.gdx.graphics.g2d.SpriteBatch();   // made inside a render frame, as in MyScreen
        try {
            profileBatch.setProjectionMatrix(camera(0).combined);
            profileBatch.setColor(1f, 1f, 1f, 1f);
            profileBatch.begin();
            com.badlogic.gdx.utils.Array<com.badlogic.gdx.scenes.scene2d.Actor> actors = stage(0).getActors();
            for (int i = 0; i < actors.size; i++) {
                com.badlogic.gdx.scenes.scene2d.Actor actor = actors.get(i);
                if (actor instanceof com.obtuse.game.gameobjects.fight.Profile && actor.isVisible())
                    actor.draw(profileBatch, 1);
            }
        }
        catch (Throwable e) {e.printStackTrace();}
        finally {
            try { if (profileBatch.isDrawing()) profileBatch.end(); } catch (Throwable e) {e.printStackTrace();}
        }
    }

    @Override
    public void create() {

    }

    @Override
    protected void loop() {
        if (gameGame != null && gameGame.level instanceof com.obtuse.game.maingame.fight.levels.FightLevel) {
            ((com.obtuse.game.maingame.fight.levels.FightLevel) gameGame.level).tickDuelView();
            ((com.obtuse.game.maingame.fight.levels.FightLevel) gameGame.level).tickSummonSlots();
        }
        gameGame.run();
    }
}
