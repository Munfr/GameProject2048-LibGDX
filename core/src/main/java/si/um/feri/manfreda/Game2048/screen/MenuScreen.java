package si.um.feri.manfreda.Game2048.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.audio.Sound;

import si.um.feri.manfreda.Game2048.Game2048;
import si.um.feri.manfreda.Game2048.assets.AssetDescriptors;
import si.um.feri.manfreda.Game2048.config.GameConfig;
import si.um.feri.manfreda.Game2048.assets.RegionNames;


public class MenuScreen extends ScreenAdapter {
    private final Game2048 game;

    private Stage stage;
    private Skin skin;
    private TextureAtlas atlas;
    private Sound clickSound;

    private boolean darkMode;
    private String theme;

    public MenuScreen(Game2048 game) {
        this.game = game;
    }

    @Override
    public void show() {

        stage = new Stage(
            new FitViewport(GameConfig.WORLD_WIDTH, GameConfig.WORLD_HEIGHT)
        );

        skin = game.getAssetManager().get(
            AssetDescriptors.UI_SKIN
        );

        darkMode = game.getGamePreferences().isDarkMode();

        theme = darkMode ? RegionNames.DARK : RegionNames.LIGHT;

        atlas = game.getAssetManager().get(
            darkMode ? AssetDescriptors.DARK_GAMEPLAY
                : AssetDescriptors.LIGHT_GAMEPLAY
        );

        clickSound = game.getAssetManager().get(
            AssetDescriptors.CLICK_SOUND
        );

        // omogoci se zaznavanje klikov
        Gdx.input.setInputProcessor(stage);

        createMenu();

        game.setGameplayActive(false);
    }

    private void createMenu() {

        // tabela za razporeditev elementov
        Table table = new Table();
        table.setFillParent(true);
        table.center();

        // logo igre
        Image logo = new Image(
            atlas.findRegion(RegionNames.TILE_2048 + theme)
        );

        // slogan
        Label slogan = new Label(
            "Slide. Merge. Repeat.",
            skin,
            "title-white"
        );

        slogan.setColor(darkMode ? Color.WHITE : Color.BLACK);

        // gumbi
        TextButton playButton = new TextButton("PLAY", skin);
        TextButton leaderboardButton = new TextButton("LEADERBOARD", skin);
        TextButton settingsButton = new TextButton("SETTINGS", skin);
        TextButton quitButton = new TextButton("QUIT", skin);

        // dodajanje gradnikov v tabelo
        table.add(logo).size(140, 140).padBottom(15);
        table.row(); // zakljuci trenutno vrstico tabele in gre v novo

        table.add(slogan).padBottom(35);
        table.row();

        table.add(playButton).size(280, 60).padBottom(15);
        table.row();

        table.add(leaderboardButton).size(280, 60).padBottom(15);
        table.row();

        table.add(settingsButton).size(280, 60).padBottom(15);
        table.row();

        table.add(quitButton).size(280, 60);

        stage.addActor(table);

        // listener za zaznavanje klikov na gumb leaderboard
        leaderboardButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (game.getGamePreferences().isSoundEnabled()) {
                    clickSound.play(0.5f);
                }

                game.setScreen(new LeaderboardScreen(game));
                dispose();
            }
        });

        quitButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (game.getGamePreferences().isSoundEnabled()) {
                    clickSound.play(0.5f);
                }

                Gdx.app.exit();
            }
        });

        settingsButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (game.getGamePreferences().isSoundEnabled()) {
                    clickSound.play(0.5f);
                }

                game.setScreen(new SettingsScreen(game));
                dispose();
            }
        });

        playButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (game.getGamePreferences().isSoundEnabled()) {
                    clickSound.play(0.5f);
                }

                game.setScreen(new GameplayScreen(game));
                dispose();
            }
        });
    }

    @Override
    public void render(float delta) {
        if (game.getGamePreferences().isDarkMode()) {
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
