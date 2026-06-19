package io.ApProject.AngryBirdsOldSchool;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.graphics.OrthographicCamera;

public class InfoPage implements Screen {
    private SpriteBatch batch;
    private Texture mainBackground,Back,HowToPlay,Birds,Pigs,Information,Obstacles,ComingSoon;
    private Rectangle BackBounds;
    private Vector3 touchPoint;
    private OrthographicCamera camera;
    private Screen previousScreen;


    public InfoPage(Screen previousScreen) {
        this.previousScreen=previousScreen;
        batch=new SpriteBatch();
        touchPoint=new Vector3();
        camera=new OrthographicCamera();
        camera.setToOrtho(false,Gdx.graphics.getWidth(),Gdx.graphics.getHeight());
    }

    @Override
    public void show() {
        mainBackground = new Texture("MainBackgroundBlur.png");
        Information = new Texture("InformationHeader.png");
        ComingSoon = new Texture("ComingSoonButton.png");
        Back =new Texture("BackButton.png");
        HowToPlay =new Texture("HowToPlayButton.png");
        Birds=new Texture("BirdsButton.png");
        Pigs=new Texture("PigsButton.png");
        Obstacles=new Texture("ObstaclesButton.png");

        BackBounds = new Rectangle(7,1024-0- Back.getHeight(),Back.getWidth(),Back.getHeight());

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0.8f, 1, 1);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        batch.draw(mainBackground, 0, 0,Gdx.graphics.getWidth(),Gdx.graphics.getHeight());
        batch.draw(ComingSoon, 1131, 1024-233- ComingSoon.getHeight());
        batch.draw(HowToPlay, 31, 1024-233- HowToPlay.getHeight());
        batch.draw(Birds, 306, 1024-233- Birds.getHeight());
        batch.draw(Pigs, 581, 1024-233- Pigs.getHeight());
        batch.draw(Information, 497, 1024-0- Information.getHeight());
        batch.draw(Obstacles, 856, 1024-233- Obstacles.getHeight());

        batch.draw(Back, BackBounds.x, BackBounds.y);

        batch.end();

        if (Gdx.input.justTouched()) {
            camera.unproject(touchPoint.set(Gdx.input.getX(),Gdx.input.getY(), 0));

            if (BackBounds.contains(touchPoint.x,touchPoint.y)) {
                ((Main)Gdx.app.getApplicationListener()).setScreen(previousScreen);
            }
        }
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
    public void dispose() {
        batch.dispose();
        mainBackground.dispose();
        HowToPlay.dispose();
        Birds.dispose();
        Pigs.dispose();
        Obstacles.dispose();
        Information.dispose();
        Back.dispose();
        ComingSoon.dispose();
    }
}
