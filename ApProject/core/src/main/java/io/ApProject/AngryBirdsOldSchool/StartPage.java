package io.ApProject.AngryBirdsOldSchool;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.audio.Music;

public class StartPage implements Screen {
    private SpriteBatch batch;
    private Texture mainBackground,startButton,logo;
    private Texture yellowBirdMoving,blackBirdStatic,blueBirdStatic;
    private Texture kingPigStatic,nervousPigStatic,helmetPigStatic;
    private Rectangle startButtonBounds;
    private Vector3 touchPoint;
    private OrthographicCamera camera;
    private Music backgroundMusic;

    public StartPage() {
        batch=new SpriteBatch();
        touchPoint=new Vector3();
        camera=new OrthographicCamera();
        camera.setToOrtho(false,Gdx.graphics.getWidth(),Gdx.graphics.getHeight());
    }

    @Override
    public void show() {
        mainBackground = new Texture("MainBackground.png");
        startButton = new Texture("StartButton.png");
        logo = new Texture("Logo.png");
        yellowBirdMoving=new Texture("YellowBirdMoving.png");
        blackBirdStatic=new Texture("BlackBirdStatic.png");
        blueBirdStatic=new Texture("BlueBirdStatic.png");
        kingPigStatic = new Texture("KingPigStatic.png");
        nervousPigStatic = new Texture("NervousPigStatic.png");
        helmetPigStatic = new Texture("HelmetPigStatic.png");

        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("background.mp3"));
        backgroundMusic.setLooping(true);
        backgroundMusic.play();

        startButtonBounds = new Rectangle(515,1024-440-startButton.getHeight(),startButton.getWidth(),startButton.getHeight());
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0,0.8f,1,1);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        batch.draw(mainBackground,0,0,Gdx.graphics.getWidth(),Gdx.graphics.getHeight());
        batch.draw(logo,458,1024-230- logo.getHeight());
        batch.draw(yellowBirdMoving, 361, 1024-84- yellowBirdMoving.getHeight());
        batch.draw(blackBirdStatic, 297, 1024-748- blackBirdStatic.getHeight());
        batch.draw(blueBirdStatic, 61, 1024-763- blueBirdStatic.getHeight());
        batch.draw(kingPigStatic, 1033, 1024-683- kingPigStatic.getHeight());
        batch.draw(nervousPigStatic, 1291, 1024-840- nervousPigStatic.getHeight());
        batch.draw(helmetPigStatic, 1155, 1024-858- helmetPigStatic.getHeight());

        batch.draw(startButton, startButtonBounds.x, startButtonBounds.y);

        batch.end();


        if (Gdx.input.justTouched()) {
            camera.unproject(touchPoint.set(Gdx.input.getX(),Gdx.input.getY(),0));

            if (startButtonBounds.contains(touchPoint.x,touchPoint.y)) {
                ((Main)Gdx.app.getApplicationListener()).setScreen(new HomePage());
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
        startButton.dispose();
        logo.dispose();
        yellowBirdMoving.dispose();
        blackBirdStatic.dispose();
        blueBirdStatic.dispose();
        kingPigStatic.dispose();
        nervousPigStatic.dispose();
        helmetPigStatic.dispose();
    }
}
