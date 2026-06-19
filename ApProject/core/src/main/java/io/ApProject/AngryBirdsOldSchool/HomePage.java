package io.ApProject.AngryBirdsOldSchool;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.graphics.OrthographicCamera;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class HomePage implements Screen {
    private SpriteBatch batch;
    private Texture mainBackground,playButton,levelButton,infographicsButton,logo;
    private Texture yellowBirdMoving,blackBirdStatic,blueBirdStatic;
    private Texture kingPigStatic,nervousPigStatic,helmetPigStatic;
    private Rectangle playButtonBounds;
    private Rectangle levelsButtonBounds;
    private Rectangle infographicButtonBounds;
    private Vector3 touchPoint;
    private OrthographicCamera camera;
    private int level;
    List<String> fileContent = new ArrayList<>();



    public HomePage() {
        batch=new SpriteBatch();
        touchPoint=new Vector3();
        camera=new OrthographicCamera();
        camera.setToOrtho(false,Gdx.graphics.getWidth(),Gdx.graphics.getHeight());
        try (BufferedReader reader = new BufferedReader(new FileReader("assets/GameData.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                fileContent.add(line);
            }
            for (int i = 0; i < fileContent.size(); i++) {
                String[] parts = fileContent.get(i).split(",");
                int l=i;
                if(parts[1].equals("yes")){
                    if (i==0){
                        level=2;
                    }
                    else if (i==1){
                        level=3;
                    }
                    else if (i==2){
                        level=4;
                    }
                }
                else if (parts[1].equals("no")) {
                    if (i==0){
                        level=1;
                        break;
                    }
                    else if (i==1){
                        level=2;
                        break;
                    }
                    else if (i==2){
                        level=3;
                        break;
                    }
                }
            }
        }
        catch (IOException e) {}

    }

    @Override
    public void show() {
        mainBackground = new Texture("MainBackground.png");
        playButton = new Texture("PlayButton.png");
        levelButton = new Texture("LevelsButton.png");
        infographicsButton = new Texture("InfoButton.png");
        logo = new Texture("Logo.png");

        yellowBirdMoving = new Texture("YellowBirdMoving.png");
        blackBirdStatic = new Texture("BlackBirdStatic.png");
        blueBirdStatic = new Texture("BlueBirdStatic.png");

        kingPigStatic = new Texture("KingPigStatic.png");
        nervousPigStatic = new Texture("NervousPigStatic.png");
        helmetPigStatic = new Texture("HelmetPigStatic.png");

        // Define bounds for the start button to handle clicking
        playButtonBounds = new Rectangle(515,1024-433- playButton.getHeight(),playButton.getWidth(),playButton.getHeight());
        levelsButtonBounds = new Rectangle(515,1024-577-levelButton.getHeight(), levelButton.getWidth(), levelButton.getHeight());
        infographicButtonBounds = new Rectangle(1357,1024-0- infographicsButton.getHeight(),infographicsButton.getWidth(),infographicsButton.getHeight());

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

        batch.draw(playButton, playButtonBounds.x, playButtonBounds.y);
        batch.draw(levelButton, levelsButtonBounds.x, levelsButtonBounds.y);
        batch.draw(infographicsButton, infographicButtonBounds.x, infographicButtonBounds.y);

        batch.end();

        if (Gdx.input.justTouched()) {
            camera.unproject(touchPoint.set(Gdx.input.getX(),Gdx.input.getY(),0));

            if (playButtonBounds.contains(touchPoint.x,touchPoint.y)) {
                if (level==1) {
                    ((Main)Gdx.app.getApplicationListener()).setScreen(new Level1Page());
                }
                else if (level==2) {
                    ((Main)Gdx.app.getApplicationListener()).setScreen(new Level2Page());
                }
                else if (level==3) {
                    ((Main)Gdx.app.getApplicationListener()).setScreen(new Level3Page());
                }
                else if (level==4) {
                    ((Main)Gdx.app.getApplicationListener()).setScreen(new LevelsPage());
                }
            }
            if (levelsButtonBounds.contains(touchPoint.x,touchPoint.y)){
                ((Main)Gdx.app.getApplicationListener()).setScreen(new LevelsPage());
            }
            if (infographicButtonBounds.contains(touchPoint.x,touchPoint.y)){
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
        playButton.dispose();
        levelButton.dispose();
        infographicsButton.dispose();
        logo.dispose();
        yellowBirdMoving.dispose();
        blackBirdStatic.dispose();
        blueBirdStatic.dispose();
        kingPigStatic.dispose();
        nervousPigStatic.dispose();
        helmetPigStatic.dispose();
    }
}
