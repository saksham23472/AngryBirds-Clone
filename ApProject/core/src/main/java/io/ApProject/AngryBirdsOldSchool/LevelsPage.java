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
public class LevelsPage implements Screen {
    private SpriteBatch batch;
    private Texture mainBackground,Level1Button,Level2Button,Level3Button,ComingSoon,logo,Home;
    private Rectangle Level1Bounds;
    private Rectangle Level2Bounds;
    private Rectangle Level3Bounds;
    private Rectangle HomeBounds;
    private Vector3 touchPoint;
    private OrthographicCamera camera;
    List<String> fileContent = new ArrayList<>();
    boolean level1;
    boolean level2;
    boolean level3;
    int level1score;
    int level2score;
    int level3score;



    public LevelsPage() {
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
                if(parts[1].equals("yes")){
                    if (i==0){
                        level1=true;
                        level1score=Integer.parseInt(parts[2]);
                    }
                    if (i==1){
                        level2=true;
                        level2score=Integer.parseInt(parts[2]);
                    }
                    if (i==2){
                        level3=true;
                        level3score=Integer.parseInt(parts[2]);
                    }
                }
                else if (parts[1].equals("no")) {
                    if (i==0){
                        level1=false;
                        level1score=Integer.parseInt(parts[2]);
                    }
                    if (i==1){
                        level2=false;
                        level2score=Integer.parseInt(parts[2]);
                    }
                    if (i==2){
                        level3=false;
                        level3score=Integer.parseInt(parts[2]);
                    }
                }
            }
        }
        catch (IOException e) {}
    }

    @Override
    public void show() {
        mainBackground = new Texture("MainBackgroundBlur.png");
        logo = new Texture("Logo.png");
        ComingSoon = new Texture("ComingSoonButton.png");
        Level1Button = new Texture("Level1Button.png");
        Level2Button = new Texture("Level2Button.png");
        Level3Button = new Texture("Level3Button.png");
        Home = new Texture("HomeButton.png");



        Level1Bounds = new Rectangle(104,1024-163- Level1Button.getHeight(),Level1Button.getWidth(),Level1Button.getHeight());
        Level2Bounds = new Rectangle(379,1024-163- Level2Button.getHeight(),Level2Button.getWidth(),Level2Button.getHeight());
        Level3Bounds = new Rectangle(654,1024-163- Level3Button.getHeight(),Level3Button.getWidth(),Level3Button.getHeight());
        HomeBounds = new Rectangle(4,1024-0- Home.getHeight(),Home.getWidth(),Home.getHeight());

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0.8f, 1, 1);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        batch.draw(mainBackground, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch.draw(logo,379,1024-0- logo.getHeight());
        batch.draw(ComingSoon, 930, 1024-163-ComingSoon.getHeight());

        batch.draw(Level1Button,Level1Bounds.x,Level1Bounds.y);
        batch.draw(Level2Button,Level2Bounds.x,Level2Bounds.y);
        batch.draw(Level3Button,Level3Bounds.x,Level3Bounds.y);
        batch.draw(Home,HomeBounds.x,HomeBounds.y);

        batch.end();

        if (Gdx.input.justTouched()) {
            camera.unproject(touchPoint.set(Gdx.input.getX(),Gdx.input.getY(),0));

            if (Level1Bounds.contains(touchPoint.x,touchPoint.y)) {
                if (level1==false){
                    ((Main)Gdx.app.getApplicationListener()).setScreen(new Level1Page());
                }
                else if (level1==true) {
                    if (level1score<200000){
                        ((Main) Gdx.app.getApplicationListener()).setScreen(new Level1Lose(level1score));
                    }
                    else if (level1score>=200000){
                        ((Main) Gdx.app.getApplicationListener()).setScreen(new Level1End(level1score));
                    }
                }
            }
            if (Level2Bounds.contains(touchPoint.x,touchPoint.y)){
                if (level2==false){
                    ((Main)Gdx.app.getApplicationListener()).setScreen(new Level2Page());
                }
                else if (level2==true) {
                    if (level2score<400000){
                        ((Main) Gdx.app.getApplicationListener()).setScreen(new Level2Lose(level2score));
                    }
                    else if (level2score>=400000){
                        ((Main) Gdx.app.getApplicationListener()).setScreen(new Level2End(level2score));
                    }
                }
            }
            if (Level3Bounds.contains(touchPoint.x,touchPoint.y)){
                if (level3==false){
                    ((Main)Gdx.app.getApplicationListener()).setScreen(new Level3Page());
                }
                else if (level3==true) {
                    if (level3score<800000){
                        ((Main) Gdx.app.getApplicationListener()).setScreen(new Level3Lose(level3score));
                    }
                    else if (level3score>=800000){
                        ((Main) Gdx.app.getApplicationListener()).setScreen(new Level3End(level3score));
                    }
                }
            }
            if (HomeBounds.contains(touchPoint.x,touchPoint.y)){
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
        Level1Button.dispose();
        Level2Button.dispose();
        Level3Button.dispose();
        logo.dispose();
        ComingSoon.dispose();
    }
}
