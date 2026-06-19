package io.ApProject.AngryBirdsOldSchool;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;


public class Slingshot {
    private Vector2 position;
    private Texture birdTexture;
    private Body birdBody;
    private World world;
    private boolean isPulling;
    private Vector2 pullVector;
    private static final float PHYSICS_SCALE = 100f;
    private static final float LAUNCH_SPEED = 10f;
    private float despawnTimer;
    private static final float DESPAWN_TIME = 5f; // Time in seconds to despawn the bird
    private LevelPage levelPage;
    private boolean needsReset;
    private String birdType;
    private boolean abilityActivated;

    public Slingshot(World world, LevelPage levelPage, float x, float y, String bird) {
        this.world = world;
        this.levelPage = levelPage;
        this.position = new Vector2(x, y);
        this.birdType = bird;
        if (bird.equals("red")) {
            this.birdTexture = new Texture("RedBird.png");
        } else if (bird.equals("black")) {
            this.birdTexture = new Texture("BlackBird.png");
        } else if (bird.equals("yellow")) {
            this.birdTexture = new Texture("YellowBird.png");
        }
        this.isPulling = false;
        this.pullVector = new Vector2();
        this.despawnTimer = 0f;
        this.needsReset = false;
        this.abilityActivated = false;
        createBirdBody();
    }

    private void createBirdBody() {
        if (birdBody != null) {
            world.destroyBody(birdBody);
        }
        birdBody = levelPage.createCircleBody(position.x, position.y, birdTexture.getWidth() / 2);
        birdBody.setTransform(position.x / PHYSICS_SCALE, position.y / PHYSICS_SCALE, 0);
        birdBody.setLinearVelocity(0, 0); // Ensure the bird starts stationary
    }

    public void update(float delta) {
        if (isPulling) {
            birdBody.setTransform(position.x / PHYSICS_SCALE - pullVector.x / PHYSICS_SCALE, position.y / PHYSICS_SCALE - pullVector.y / PHYSICS_SCALE, 0);
        } else {
            despawnTimer += delta;
            if (despawnTimer >= DESPAWN_TIME) {
                needsReset = true;
            }
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && !abilityActivated) {
            activateSpecialAbility();
        }
    }

    public void render(SpriteBatch batch, ShapeRenderer shapeRenderer) {
        if (birdBody != null) {
            batch.draw(birdTexture, birdBody.getPosition().x * PHYSICS_SCALE - birdTexture.getWidth() / 2, birdBody.getPosition().y * PHYSICS_SCALE - birdTexture.getHeight() / 2);
        }
        if (isPulling) {
            renderTrajectory(batch, shapeRenderer);
        }
    }

    private void renderTrajectory(SpriteBatch batch, ShapeRenderer shapeRenderer) {
        shapeRenderer.setProjectionMatrix(batch.getProjectionMatrix());
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0, 255, 255, 1);

        Vector2 start = new Vector2(position.x / PHYSICS_SCALE, position.y / PHYSICS_SCALE);
        Vector2 end = new Vector2(position.x / PHYSICS_SCALE - pullVector.x / PHYSICS_SCALE, position.y / PHYSICS_SCALE - pullVector.y / PHYSICS_SCALE);
        Vector2 velocity = new Vector2(end.x - start.x, end.y - start.y).nor().scl(LAUNCH_SPEED);

        for (float t = 0; t <= 1; t += 0.01f) {
            Vector2 point = start.cpy().add(velocity.cpy().scl(t)).add(0, -0.5f * 9.8f * t * t);
            shapeRenderer.circle(point.x * PHYSICS_SCALE, point.y * PHYSICS_SCALE, 2);
        }

        shapeRenderer.end();
    }

    public void startPull(float pullX, float pullY) {
        isPulling = true;
        pullVector.set(pullX, pullY);
    }

    public void release() {
        isPulling = false;
        Vector2 velocity = new Vector2(-pullVector.x / PHYSICS_SCALE, -pullVector.y / PHYSICS_SCALE).nor().scl(LAUNCH_SPEED);
        birdBody.setLinearVelocity(velocity);
        despawnTimer = 0f; // Reset the despawn timer when the bird is released
        abilityActivated = false;
    }

    public boolean isPulling() {
        return isPulling;
    }

    public Vector2 getPosition() {
        return position;
    }

    public void dispose() {
        birdTexture.dispose();
        if (birdBody != null) {
            world.destroyBody(birdBody);
        }
        abilityActivated = false;
    }

    public void resetBird() {
        if (needsReset) {
            despawnBird();
            needsReset = false;
            abilityActivated = false;
        }
    }

    private void despawnBird() {
        world.destroyBody(birdBody);
        birdBody = null;
        createBirdBody();
        despawnTimer = 0f;
        abilityActivated = false;
    }

    private void activateSpecialAbility() {
        abilityActivated = true;
        switch (birdType) {
            case "red":
                redBirdAbility();
                break;
            case "yellow":
                yellowBirdAbility();
                break;
        }
    }

    private void redBirdAbility() {
        Vector2 velocity = birdBody.getLinearVelocity();
        birdBody.applyLinearImpulse(new Vector2(0,3f), birdBody.getWorldCenter(), true);
    }

    private void yellowBirdAbility() {
        Vector2 velocity = birdBody.getLinearVelocity();
        birdBody.setLinearVelocity(velocity.scl(2.0f));
    }
}
