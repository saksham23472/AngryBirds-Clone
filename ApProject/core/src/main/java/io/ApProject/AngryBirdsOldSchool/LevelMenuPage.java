package io.ApProject.AngryBirdsOldSchool;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.graphics.OrthographicCamera;

public class LevelMenuPage implements Screen {
    private SpriteBatch batch;
    private Texture mainBackground,Back,Home,Music,Infographic;
    private Rectangle BackBounds;
    private Rectangle HomeBounds;
    private Rectangle InfographicBounds;
    private Vector3 touchPoint;
    private OrthographicCamera camera;
    private Screen previousScreen;


    public LevelMenuPage(Screen previousScreen) {
        this.previousScreen=previousScreen;
        batch=new SpriteBatch();
        touchPoint=new Vector3();
        camera=new OrthographicCamera();
        camera.setToOrtho(false,Gdx.graphics.getWidth(),Gdx.graphics.getHeight());
    }

    @Override
    public void show() {
        mainBackground = new Texture("LevelBackgroundBlur.png");
        Back = new Texture("BackButton.png");
        Home = new Texture("HomeButton.png");
        Music = new Texture("MusicButton.png");
        Infographic = new Texture("InfoButton.png");

        BackBounds = new Rectangle(7,1024-0- Back.getHeight(),Back.getWidth(),Back.getHeight());
        HomeBounds = new Rectangle(8,1024-78- Home.getHeight(),Home.getWidth(),Home.getHeight());
        InfographicBounds = new Rectangle(3,1024-237- Infographic.getHeight(),Infographic.getWidth(),Infographic.getHeight());

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0,0.8f,1,1);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        batch.draw(mainBackground, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch.draw(Music, 6, 1024-158- Music.getHeight());

        batch.draw(Back,BackBounds.x,BackBounds.y);
        batch.draw(Home,HomeBounds.x,HomeBounds.y);
        batch.draw(Infographic, InfographicBounds.x, InfographicBounds.y);

        batch.end();

        if (Gdx.input.justTouched()) {
            camera.unproject(touchPoint.set(Gdx.input.getX(), Gdx.input.getY(), 0));

            if (BackBounds.contains(touchPoint.x, touchPoint.y)) {
                ((Main)Gdx.app.getApplicationListener()).setScreen(previousScreen);
            }
            if (HomeBounds.contains(touchPoint.x, touchPoint.y)) {
                ((Main)Gdx.app.getApplicationListener()).setScreen(new HomePage());
            }
            if (InfographicBounds.contains(touchPoint.x, touchPoint.y)) {
                ((Main)Gdx.app.getApplicationListener()).setScreen(new InfoPage(this));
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
        Back.dispose();
        Home.dispose();
        Music.dispose();
        Infographic.dispose();
    }
}
