package si.um.feri.manfreda.Game2048.screen;

import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;

import si.um.feri.manfreda.Game2048.Game2048;
import si.um.feri.manfreda.Game2048.assets.AssetDescriptors;
import si.um.feri.manfreda.Game2048.config.GameConfig;
import si.um.feri.manfreda.Game2048.assets.RegionNames;

public class IntroScreen extends ScreenAdapter {
    private final Game2048 game;

    private Stage stage;
    private Skin skin;
    private TextureAtlas atlas;
    private Sound mergeSound;
    private Sound winSound;
    private ParticleEffect mergeEffect;

    private boolean darkMode;
    private String theme;

    private static final float TILE_SIZE = 160f;

    private boolean animationFinished = false;

    public IntroScreen(Game2048 game) {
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

        mergeSound = game.getAssetManager().get(
            AssetDescriptors.MERGE_SOUND
        );

        winSound = game.getAssetManager().get(
            AssetDescriptors.WIN_SOUND
        );

        // naredi kopijo sistema delcev ker med izvajanjem spreminja svoje stanje
        mergeEffect = new ParticleEffect(
            game.getAssetManager().get(AssetDescriptors.MERGE_EFFECT)
        );

        mergeEffect.scaleEffect(5f, 5f, 5f);

        startAnimation();
    }


    private void startAnimation() {

        // izracun sredinskega polozaja poloscic, (centerX,centerY)-> spodnji levi kot ploscice na sredini ekrana
        float centerX = (GameConfig.WORLD_WIDTH - TILE_SIZE) / 2;
        float centerY = (GameConfig.WORLD_HEIGHT - TILE_SIZE) / 2;

        Image leftTile = createTile(512, 40, centerY);
        Image rightTile = createTile(512, 600, centerY);

        // zacetni alfa, prosojnost
        leftTile.getColor().a = 0;
        rightTile.getColor().a = 0;

        // animacija leve ploscice, sequence-> dejanja se izvajajo eno za drugim
        leftTile.addAction(Actions.sequence(
            Actions.fadeIn(0.5f),
            Actions.moveTo(
                centerX, centerY, 0.8f,
                Interpolation.smooth
            )
        ));

        // animacija desne ploscice
        rightTile.addAction(Actions.sequence(
            Actions.fadeIn(0.5f),
            Actions.moveTo(
                centerX, centerY, 0.8f,
                Interpolation.smooth
            )
        ));

        // po koncu premikanja se ploscici zdruzijo
        stage.addAction(Actions.sequence(
            Actions.delay(1.3f), // pocaka 1.3 sekunde ker 0.5 + 0.8 preden izvede to animacijo merge
            Actions.run(() -> {
                leftTile.remove();
                rightTile.remove();

                mergeTo1024(centerX, centerY);
            })
        ));
    }

    private void mergeTo1024(float x, float y) {

        mergeSound.play(0.5f);

        Image tile1024 = createTile(1024, x, y);

        // ucinek povecanja ob zdruzitvi
        tile1024.addAction(Actions.sequence(
            Actions.scaleTo(1.2f, 1.2f, 0.15f),
            Actions.scaleTo(1f, 1f, 0.15f),
            Actions.moveTo(x - 200, y, 0.4f)
        ));

        Image secondTile = createTile(1024, x + 250, y);
        secondTile.getColor().a = 0;

        secondTile.addAction(Actions.sequence(
            Actions.delay(0.3f),
            Actions.fadeIn(0.4f),
            Actions.moveTo(x, y, 0.6f)
        ));

        tile1024.addAction(Actions.sequence(
            Actions.delay(0.7f),
            Actions.moveTo(x, y, 0.6f)
        ));

        stage.addAction(Actions.sequence(
            Actions.delay(1.3f),
            Actions.run(() -> {
                tile1024.remove();
                secondTile.remove();

                mergeTo2048(x, y);
            })
        ));
    }

    private void mergeTo2048(float x, float y) {

        winSound.play(0.5f);

        Image tile2048 = createTile(2048, x, y);

        // nastavi polozaj efekta na sredino
        mergeEffect.setPosition(
            x + TILE_SIZE / 2,
            y + TILE_SIZE / 2
        );

        mergeEffect.start();

        // animacija koncne ploscice
        tile2048.addAction(Actions.sequence(
            Actions.scaleTo(1.4f, 1.4f, 0.25f),
            Actions.scaleTo(1.1f, 1.1f, 0.25f)
        ));

        // napis pod ploscico
        Label slogan = new Label(
            "Slide. Merge. Repeat.",
            skin,
            "title-white"
        );

        slogan.setColor(darkMode ? Color.WHITE : Color.BLACK);

        slogan.setAlignment(Align.center);
        slogan.setFontScale(1.2f);
        slogan.setSize(GameConfig.WORLD_WIDTH, 50);
        slogan.setPosition(0, y - 100);
        slogan.getColor().a = 0;

        stage.addActor(slogan);

        slogan.addAction(Actions.sequence(
            Actions.delay(0.5f),
            Actions.fadeIn(0.6f)
        ));

        // ozacni se konec animacije
        stage.addAction(Actions.sequence(
            Actions.delay(2f),
            Actions.fadeOut(0.6f),
            Actions.run(() -> animationFinished = true)
        ));
    }

    private Image createTile(int value, float x, float y) {

        // pridobitev textur iz atlasa
        Image tile = new Image(
            atlas.findRegion("tile_" + value + theme)
        );

        tile.setSize(TILE_SIZE, TILE_SIZE);
        tile.setPosition(x, y);
        // sredisce za rotiranje, skaliranje na sredini ploscice
        tile.setOrigin(Align.center);

        stage.addActor(tile);

        return tile;
    }

    @Override
    public void render(float delta) {
        if (darkMode) {
            ScreenUtils.clear(0.082f, 0.090f, 0.110f, 1f);
        } else {
            ScreenUtils.clear(0.98f, 0.96f, 0.92f, 1f);
        }

        stage.act(delta); // posodablja vse actorje in izvaja njihove animacije
        stage.draw();

        if (!mergeEffect.isComplete()) {
            stage.getBatch().begin();
            mergeEffect.draw(stage.getBatch(), delta);
            stage.getBatch().end();
        }

        // po koncu animacije se odpre glavni meni
        if (animationFinished) {
            game.setScreen(new MenuScreen(game));
            dispose();
        }
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void dispose() {
        mergeEffect.dispose();
        stage.dispose();
    }
}
