package io.ApProject.AngryBirdsOldSchool;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

public class Pig {
    private Texture pigTexture;
    private Body pigBody;
    private World world;
    private float health;
    private static final float PHYSICS_SCALE = 100f;
    private LevelPage levelpage;
    private boolean needsDespawn;

    public Pig(World world, LevelPage levelPage, float x, float y, float width, float height,String type) {
        this.world = world;
        this.levelpage = levelPage;
        if (type.equals("small")) {
            pigTexture = new Texture(Gdx.files.internal("SmallPig.png"));
            this.health = 100f;
        }
        else if (type.equals("helmet")) {
            pigTexture = new Texture(Gdx.files.internal("HelmetPig.png"));
            this.health = 200f;
        }
        else if (type.equals("king")) {
            pigTexture = new Texture(Gdx.files.internal("KingPig.png"));
            this.health = 400f;
        }
        this.needsDespawn = false;
        createPigBody(x, y, width, height);
    }

    private void createPigBody(float x, float y, float width, float height) {
        pigBody = levelpage.createBoxBody(x, y, width, height);
        pigBody.setTransform(x / PHYSICS_SCALE, y / PHYSICS_SCALE, 0);
        pigBody.setUserData(this); // Set user data to identify the pig
    }

    public void render(SpriteBatch batch) {
        if (pigBody != null) {
            batch.draw(pigTexture, pigBody.getPosition().x * PHYSICS_SCALE - pigTexture.getWidth() / 2, pigBody.getPosition().y * PHYSICS_SCALE - pigTexture.getHeight() / 2);
        }
    }

    public boolean takeDamage(float damage) {
        health -= damage;
        needsDespawn = false;
        if (health <= 0) {
            needsDespawn = true;
        }
        return needsDespawn;
    }

    public void despawn() {
        if (needsDespawn && pigBody != null) {
            world.destroyBody(pigBody);
            pigBody = null;
        }
    }

    public boolean isDespawned() {
        return needsDespawn;
    }

    public void dispose() {
        pigTexture.dispose();
    }
}
