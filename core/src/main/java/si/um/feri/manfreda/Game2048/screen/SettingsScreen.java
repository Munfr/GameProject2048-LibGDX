package si.um.feri.manfreda.Game2048.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import si.um.feri.manfreda.Game2048.Game2048;
import si.um.feri.manfreda.Game2048.assets.AssetDescriptors;
import si.um.feri.manfreda.Game2048.assets.RegionNames;
import si.um.feri.manfreda.Game2048.config.GameConfig;
import si.um.feri.manfreda.Game2048.config.GamePreferences;

public class SettingsScreen extends ScreenAdapter {

    private final Game2048 game;

    private Stage stage;
    private Skin skin;
    private TextureAtlas atlas;
    private GamePreferences preferences;

    public SettingsScreen(Game2048 game) {
        this.game = game;
    }

    @Override
    public void show() {
        stage = new Stage(
            new FitViewport(
                GameConfig.WORLD_WIDTH,
                GameConfig.WORLD_HEIGHT
            )
        );

        skin = game.getAssetManager().get(
            AssetDescriptors.UI_SKIN
        );

        atlas = game.getAssetManager().get(
            AssetDescriptors.DARK_GAMEPLAY
        );

        preferences = game.getGamePreferences();

        Gdx.input.setInputProcessor(stage);

        createSettings();
    }

    private void createSettings() {

        Table table = new Table();
        table.setFillParent(true);
        table.center();

        Label title = new Label("SETTINGS", skin, "title-white");

        title.setColor(
            preferences.isDarkMode() ? Color.WHITE : Color.BLACK
        );

        TextureRegionDrawable sun = new TextureRegionDrawable(
            atlas.findRegion(RegionNames.SUN + RegionNames.DARK)
        );

        TextureRegionDrawable moon = new TextureRegionDrawable(
            atlas.findRegion(RegionNames.MOON + RegionNames.DARK)
        );

        ImageButton themeButton = new ImageButton(
            preferences.isDarkMode() ? moon : sun
        );

        themeButton.getImage().setColor(
            preferences.isDarkMode() ? Color.WHITE : Color.ORANGE
        );

        SelectBox<Integer> boardSize = new SelectBox<>(skin);
        boardSize.setItems(3, 4, 5);
        boardSize.setSelected(preferences.getBoardSize());

        CheckBox soundCheckBox = new CheckBox("", skin);
        soundCheckBox.setChecked(preferences.isSoundEnabled());

        CheckBox musicCheckBox = new CheckBox("", skin);
        musicCheckBox.setChecked(preferences.isMusicEnabled());

        TextButton backButton = new TextButton("BACK", skin);

        table.add(title).colspan(2).padBottom(40);
        table.row();

        table.add(new Label("Theme", skin)).left();
        table.add(themeButton).size(60, 60).pad(15);
        table.row();

        table.add(new Label("Board size", skin)).left();
        table.add(boardSize).width(150).pad(15);
        table.row();

        table.add(new Label("Sound effects", skin)).left();
        table.add(soundCheckBox).pad(15);
        table.row();

        table.add(new Label("Music", skin)).left();
        table.add(musicCheckBox).pad(15);
        table.row();

        table.add(backButton).colspan(2)
            .size(280, 60).padTop(40);

        stage.addActor(table);

        themeButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {

                boolean darkMode = !preferences.isDarkMode();

                preferences.setDarkMode(darkMode);

                themeButton.getStyle().imageUp =
                    darkMode ? moon : sun;

                themeButton.getImage().setColor(
                    darkMode ? Color.WHITE : Color.ORANGE
                );

                title.setColor(darkMode ? Color.WHITE : Color.BLACK);
            }
        });

        boardSize.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                preferences.setBoardSize(boardSize.getSelected());
            }
        });

        soundCheckBox.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                preferences.setSoundEnabled(
                    soundCheckBox.isChecked()
                );
            }
        });

        musicCheckBox.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                preferences.setMusicEnabled(
                    musicCheckBox.isChecked()
                );

                game.updateMusic();
            }
        });

        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new MenuScreen(game));
                dispose();
            }
        });
    }

    @Override
    public void render(float delta) {
        if (preferences.isDarkMode()) {
            ScreenUtils.clear(0.082f, 0.090f, 0.110f, 1f);
        } else {
            ScreenUtils.clear(0.98f, 0.96f, 0.92f, 1f);
        }

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void dispose() {
        stage.dispose();
    }
}
