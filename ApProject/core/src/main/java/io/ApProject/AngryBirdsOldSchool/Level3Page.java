package io.ApProject.AngryBirdsOldSchool;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.math.Vector2;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class Level3Page implements Screen, ContactListener, LevelPage {
    private SpriteBatch batch;
    private ShapeRenderer shapeRenderer;
    private Texture mainBackground, Menu, Slingshot, birdnumbers3, birdnumbers2, birdnumbers1, birdnumbers0;
    private Rectangle EndGameBounds;
    private Rectangle MenuBounds;
    private Vector3 touchPoint;
    private OrthographicCamera camera;
    private World world;
    private Box2DDebugRenderer debugRenderer;
    private static final float PHYSICS_SCALE=100f;
    private static final float GRAVITY=-9.8f;
    private Slingshot slingshot;
    private List<Pig> pigs;
    private List<Obstacle> obstacles;
    private int score=0;
    private int numberofPigs=1;
    private int numberofbirds=4;
    private boolean scoreupdatepig=false;
    private boolean scoreupdateobstacle=false;
    private float delayTimer=0f;
    private static final float DELAY_DURATION=5f;

    public Level3Page() {
        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();
        touchPoint = new Vector3();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        world = new World(new Vector2(0, GRAVITY), true);
        world.setContactListener(this);
        debugRenderer = new Box2DDebugRenderer();
        pigs = new ArrayList<>();
        obstacles = new ArrayList<>();
    }

    @Override
    public void show() {
        mainBackground = new Texture("LevelBackground.png");
        Menu=new Texture("MenuButton.png");
        Slingshot=new Texture("Slingshot.png");
        MenuBounds=new Rectangle(0, 1024 - 0 - Menu.getHeight(), Menu.getWidth(), Menu.getHeight());
        birdnumbers3=new Texture("Black3.png");
        birdnumbers2=new Texture("Black2.png");
        birdnumbers1=new Texture("Black1.png");
        birdnumbers0=new Texture("Black0.png");
        createGroundBody();
        slingshot=new Slingshot(world,this,148,1024-634-40,"black");

        pigs.add(new Pig(world,this,1156,1024-637-187-2,170,187,"king"));
        obstacles.add(new Obstacle(world,this,1006,1024-608-78-2,85,78,"stone","square"));
        obstacles.add(new Obstacle(world,this,1006,1024-692-78-2,85,78,"stone","square"));
        obstacles.add(new Obstacle(world,this,1006,1024-776-78-2,85,78,"stone","square"));
        obstacles.add(new Obstacle(world,this,1139,1024-833-18-2,203,18,"stone","horizontal"));
    }

    private void createGroundBody() {
        BodyDef groundBodyDef = new BodyDef();
        groundBodyDef.position.set(0, 0);
        Body groundBody = world.createBody(groundBodyDef);

        float groundY = (1024 - 869) / PHYSICS_SCALE;

        PolygonShape groundShape = new PolygonShape();
        groundShape.setAsBox(1440 / (PHYSICS_SCALE), 1 / PHYSICS_SCALE, new Vector2(0, groundY), 0);

        PolygonShape borderShape = new PolygonShape();
        float halfHeight = (1024 / 2.0f) / PHYSICS_SCALE;
        borderShape.setAsBox(1 / PHYSICS_SCALE, halfHeight, new Vector2(1440 / PHYSICS_SCALE, halfHeight), 0);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = groundShape;
        fixtureDef.friction = 100f;
        groundBody.createFixture(fixtureDef);

        FixtureDef borderFixtureDef = new FixtureDef();
        borderFixtureDef.shape = borderShape;
        borderFixtureDef.friction = 0.5f;
        groundBody.createFixture(borderFixtureDef);


        groundShape.dispose();
        borderShape.dispose();
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0.8f, 1, 1);
        world.step(delta, 6, 2);

        camera.update();
        batch.setProjectionMatrix(camera.combined);
        shapeRenderer.setProjectionMatrix(camera.combined);

        batch.begin();
        batch.draw(mainBackground, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch.draw(Menu, MenuBounds.x, MenuBounds.y);
        batch.draw(Slingshot,189-135, 1024 - 633 - 233,135,233);
        if (numberofbirds==3){
            batch.draw(birdnumbers3,89,1024-38-114,187,114);
        }
        else if (numberofbirds==2){
            batch.draw(birdnumbers2,89,1024-38-114,187,114);
        }
        else if (numberofbirds==1){
            batch.draw(birdnumbers1,89,1024-38-114,187,114);
        }
        else if (numberofbirds==0) {
            batch.draw(birdnumbers0,89,1024-38-114,187,114);
        }

        Iterator<Pig> pigIterator = pigs.iterator();
        while (pigIterator.hasNext()) {
            Pig pig = pigIterator.next();
            pig.render(batch);
            pig.despawn();
            if (pig.isDespawned()) {
                pigIterator.remove();
            }
        }

        Iterator<Obstacle> obstacleIterator = obstacles.iterator();
        while (obstacleIterator.hasNext()) {
            Obstacle obstacle = obstacleIterator.next();
            obstacle.render(batch);
            obstacle.despawn();
            if (obstacle.isDespawned()) {
                obstacleIterator.remove();
            }
        }

        slingshot.render(batch, shapeRenderer);
        batch.end();

        debugRenderer.render(world, camera.combined);

        if (Gdx.input.justTouched()) {
            camera.unproject(touchPoint.set(Gdx.input.getX(), Gdx.input.getY(), 0));

            if (MenuBounds.contains(touchPoint.x, touchPoint.y)) {
                ((Main) Gdx.app.getApplicationListener()).setScreen(new LevelMenuPage(this));
            }
        }

        if (Gdx.input.isTouched()) {
            camera.unproject(touchPoint.set(Gdx.input.getX(), Gdx.input.getY(), 0));
            slingshot.startPull(touchPoint.x - slingshot.getPosition().x, touchPoint.y - slingshot.getPosition().y);
        }
        else if (slingshot.isPulling()) {
            slingshot.release();
            numberofbirds--;
        }
        if (numberofbirds == 0) {
            if (numberofPigs > 0) {
                delayTimer += delta; // Increment the timer
                if (delayTimer >= DELAY_DURATION) {
                    ((Main) Gdx.app.getApplicationListener()).setScreen(new Level3Lose(score));
                }
            }
        }

        slingshot.update(delta);
        slingshot.resetBird();
    }

    @Override
    public void resize(int width, int height) {}

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void endContact(Contact contact) {}

    @Override
    public void preSolve(Contact contact, Manifold oldManifold) {}

    @Override
    public void postSolve(Contact contact, ContactImpulse impulse) {}

    @Override
    public void dispose() {
        batch.dispose();
        shapeRenderer.dispose();
        mainBackground.dispose();
        Menu.dispose();
        world.dispose();
        debugRenderer.dispose();
        slingshot.dispose();
        Slingshot.dispose();
        birdnumbers3.dispose();
        birdnumbers2.dispose();
        birdnumbers1.dispose();
        birdnumbers0.dispose();
        for (Pig pig : pigs) {
            pig.dispose();
        }
        for (Obstacle obstacle : obstacles) {
            obstacle.dispose();
        }
    }
    public Body createCircleBody(float x, float y, float radius) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(x / PHYSICS_SCALE, y / PHYSICS_SCALE);

        Body body = world.createBody(bodyDef);

        CircleShape shape = new CircleShape();
        shape.setRadius(radius / PHYSICS_SCALE);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.density = 1f;
        fixtureDef.friction = 0.5f; // Adjust friction to ensure the bird stops moving
        fixtureDef.restitution = 0.3f;

        body.createFixture(fixtureDef);
        shape.dispose();

        return body;
    }

    public Body createBoxBody(float x, float y, float width, float height) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(x / PHYSICS_SCALE, y / PHYSICS_SCALE);

        Body body = world.createBody(bodyDef);

        PolygonShape shape = new PolygonShape();
        shape.setAsBox(width / (2 * PHYSICS_SCALE), height / (2 * PHYSICS_SCALE));

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.density = 1f;
        fixtureDef.friction = 0.5f;
        fixtureDef.restitution = 0.3f;

        body.createFixture(fixtureDef);
        shape.dispose();

        return body;
    }

    @Override
    public void beginContact(Contact contact) {
        Fixture fixtureA=contact.getFixtureA();
        Fixture fixtureB=contact.getFixtureB();

        if (fixtureA.getBody().getUserData() instanceof Pig || fixtureB.getBody().getUserData() instanceof Pig) {
            Pig pig=(Pig) (fixtureA.getBody().getUserData() instanceof Pig ? fixtureA.getBody().getUserData() : fixtureB.getBody().getUserData());
            scoreupdatepig=pig.takeDamage(60f);
            if (scoreupdatepig==true){
                score+=800000;
                numberofPigs--;
                if (numberofPigs==0){
                    ((Main) Gdx.app.getApplicationListener()).setScreen(new Level3End(score));
                }
            }
        }

        if (fixtureA.getBody().getUserData() instanceof Obstacle || fixtureB.getBody().getUserData() instanceof Obstacle) {
            Obstacle obstacle = (Obstacle) (fixtureA.getBody().getUserData() instanceof Obstacle ? fixtureA.getBody().getUserData() : fixtureB.getBody().getUserData());
            scoreupdateobstacle=obstacle.takeDamage(40f); // Adjust damage value as needed
            if(scoreupdateobstacle==true){
                score+=50000;
            }
        }
    }
}
