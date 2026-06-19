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

public class Level2End implements Screen {
    private SpriteBatch batch;
    private Texture mainBackground, LevelCompletionHeader, Level2Header, Star1, Star2, Star3, scoreTexture, PlayAgainButton, NextLevelButton, HomeButton;
    private Rectangle PlayAgainBounds;
    private Rectangle NextLevelBounds;
    private Rectangle HomeButtonBounds;
    private Vector3 touchPoint;
    private OrthographicCamera camera;
    private int playerScore = 0;
    List<String> fileContent = new ArrayList<>();
    List<String> fileContents = new ArrayList<>();
    int oldscore=0;

    public Level2End(int score) {
        batch = new SpriteBatch();
        touchPoint = new Vector3();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        playerScore += score;
        try (BufferedReader reader = new BufferedReader(new FileReader("assets/GameData.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                fileContent.add(line);
            }
            for (int i = 0; i < fileContent.size(); i++) {
                String[] parts = fileContent.get(i).split(",");
                if(parts[0].equals("2")){
                    oldscore=Integer.parseInt(parts[2]);
                }
            }
        }
        catch (IOException e) {}
        if(playerScore>oldscore){
            try (BufferedReader reader = new BufferedReader(new FileReader("assets/GameData.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    fileContents.add(line);
                }
                for (int i = 0; i < fileContents.size(); i++) {
                    String[] parts = fileContents.get(i).split(",");
                    if (parts[0].equals("2")) {
                        parts[1] = "yes";
                        parts[2] = String.valueOf(score);
                        fileContents.set(i, String.join(",", parts)); // Reconstruct the line
                    }
                }
                try (BufferedWriter writer = new BufferedWriter(new FileWriter("assets/GameData.txt"))) {
                    for (String updatedLine : fileContents) {
                        writer.write(updatedLine);
                        writer.newLine();
                    }
                }

            } catch (IOException e) {}
        }
    }

    @Override
    public void show() {
        mainBackground = new Texture("LevelBackground.png");
        LevelCompletionHeader = new Texture("LevelCompleteHeader.png");
        Level2Header = new Texture("Level2CompletionHeader.png");
        Star1 = new Texture("FullStar.png");
        Star2 = new Texture("FullStar.png");
        Star3 = new Texture("FullStar.png");
        scoreTexture = new Texture("Score500.png");
        if (playerScore == 425000) {
            Star1 = new Texture("FullStar.png");
            Star2 = new Texture("FullStar.png");
            Star3 = new Texture("EmptyStar.png");
            scoreTexture = new Texture("Score425.png");
        }
        else if (playerScore == 450000){
            Star1 = new Texture("FullStar.png");
            Star2 = new Texture("FullStar.png");
            Star3 = new Texture("EmptyStar.png");
            scoreTexture = new Texture("Score450.png");
        }
        else if (playerScore == 475000){
            Star1 = new Texture("FullStar.png");
            Star2 = new Texture("FullStar.png");
            Star3 = new Texture("EmptyStar.png");
            scoreTexture = new Texture("Score475.png");
        }
        else if (playerScore == 400000){
            Star1 = new Texture("FullStar.png");
            Star2 = new Texture("FullStar.png");
            Star3 = new Texture("EmptyStar.png");
            scoreTexture = new Texture("Score400.png");
        }
        PlayAgainButton = new Texture("PlayAgainButton.png");
        NextLevelButton = new Texture("NextLevelButton.png");
        HomeButton = new Texture("HomeButton.png");

        PlayAgainBounds = new Rectangle(720, 1024 - 317 - PlayAgainButton.getHeight(), PlayAgainButton.getWidth(), PlayAgainButton.getHeight());
        NextLevelBounds = new Rectangle(720, 1024 - 470 - NextLevelButton.getHeight(), NextLevelButton.getWidth(), NextLevelButton.getHeight());
        HomeButtonBounds = new Rectangle(888, 1024 - 614 - HomeButton.getHeight(), HomeButton.getWidth(), HomeButton.getHeight());
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0.8f, 1, 1);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        batch.draw(mainBackground, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch.draw(LevelCompletionHeader, 422, 1024 - 15 - LevelCompletionHeader.getHeight());
        batch.draw(Level2Header, 0, 1024 - 139 - Level2Header.getHeight());
        batch.draw(Star1, 0, 1024 - 462 - Star1.getHeight());
        batch.draw(Star2, 178, 1024 - 361 - Star2.getHeight());
        batch.draw(Star3, 379, 1024 - 462 - Star3.getHeight());
        batch.draw(scoreTexture, 0, 1024 - 634 - scoreTexture.getHeight());

        batch.draw(PlayAgainButton, PlayAgainBounds.x, PlayAgainBounds.y);
        batch.draw(NextLevelButton, NextLevelBounds.x, NextLevelBounds.y);
        batch.draw(HomeButton, HomeButtonBounds.x, HomeButtonBounds.y);

        batch.end();

        if (Gdx.input.justTouched()) {
            camera.unproject(touchPoint.set(Gdx.input.getX(), Gdx.input.getY(), 0));

            if (PlayAgainBounds.contains(touchPoint.x, touchPoint.y)) {
                ((Main) Gdx.app.getApplicationListener()).setScreen(new Level2Page());
            }
            if (NextLevelBounds.contains(touchPoint.x, touchPoint.y)) {
                ((Main) Gdx.app.getApplicationListener()).setScreen(new Level3Page());
            }
            if (HomeButtonBounds.contains(touchPoint.x, touchPoint.y)) {
                ((Main) Gdx.app.getApplicationListener()).setScreen(new HomePage());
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
        LevelCompletionHeader.dispose();
        Level2Header.dispose();
        Star1.dispose();
        Star2.dispose();
        Star3.dispose();
        scoreTexture.dispose();
        PlayAgainButton.dispose();
        NextLevelButton.dispose();
        HomeButton.dispose();
    }
}
