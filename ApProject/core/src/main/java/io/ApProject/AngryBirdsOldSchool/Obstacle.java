package io.ApProject.AngryBirdsOldSchool;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

public class Obstacle {
    private Texture obstacleTexture;
    private Body obstacleBody;
    private World world;
    private float health;
    private static final float PHYSICS_SCALE = 100f;
    private LevelPage levelpage;
    private boolean needsDespawn;

    public Obstacle(World world, LevelPage levelPage, float x, float y, float width, float height,String material,String shape) {
        this.world = world;
        this.levelpage = levelPage;
        if (material=="glass") {
            if(shape=="square"){
                this.obstacleTexture = new Texture("GlassSquare.png");
                this.health=40f;
            }
            else if (shape=="horizontal") {
                this.obstacleTexture = new Texture("GlassHorizontal.png");
                this.health=40f;
            }
        }
        else if (material=="wood") {
            if(shape=="square"){
                this.obstacleTexture = new Texture("WoodSquare.png");
                this.health=80f;
            }
            else if (shape=="horizontal") {
                this.obstacleTexture = new Texture("WoodHorizontal.png");
                this.health=80f;
            }
        }
        else if (material=="stone") {
            if(shape=="square"){
                this.obstacleTexture = new Texture("StoneSquare.png");
                this.health=120f;
            }
            else if (shape=="horizontal") {
                this.obstacleTexture = new Texture("StoneHorizontal.png");
                this.health=120f;
            }
        }
        this.needsDespawn = false;
        createObstacleBody(x, y, width, height);
    }

    private void createObstacleBody(float x, float y, float width, float height) {
        obstacleBody = levelpage.createBoxBody(x, y, width, height);
        obstacleBody.setTransform(x / PHYSICS_SCALE, y / PHYSICS_SCALE, 0);
        obstacleBody.setUserData(this); // Set user data to identify the obstacle
    }

    public void render(SpriteBatch batch) {
        if (obstacleBody != null) {
            batch.draw(obstacleTexture, obstacleBody.getPosition().x * PHYSICS_SCALE - obstacleTexture.getWidth() / 2, obstacleBody.getPosition().y * PHYSICS_SCALE - obstacleTexture.getHeight() / 2);
        }
    }

    public boolean takeDamage(float damage) {
        health -= damage;
        needsDespawn=false;
        if (health <= 0) {
            needsDespawn = true;
        }
        return needsDespawn;
    }

    public void despawn() {
        if (needsDespawn && obstacleBody != null) {
            world.destroyBody(obstacleBody);
            obstacleBody = null;
        }
    }

    public boolean isDespawned() {
        return needsDespawn;
    }

    public void dispose() {
        obstacleTexture.dispose();
    }
}

