package com.obtuse.game.gameobjects.world.obstacles;

import com.obtuse.game.gameobjects.world.WorldObstacle;

public class WhiteBox extends WorldObstacle {

    public WhiteBox(float x, float y, float width, float height) {
        super("whiteBox", 1f, x, y, width, height);
    }

    @Override
    protected boolean outlined() {
        return false;
    }
}
