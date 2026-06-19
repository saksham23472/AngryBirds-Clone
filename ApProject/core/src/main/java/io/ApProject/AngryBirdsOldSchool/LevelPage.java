package io.ApProject.AngryBirdsOldSchool;

import com.badlogic.gdx.physics.box2d.Body;

public interface LevelPage {
    Body createBoxBody(float x, float y, float width, float height);
    Body createCircleBody(float x, float y, float radius);
}
