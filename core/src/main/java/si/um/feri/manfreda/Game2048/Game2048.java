package si.um.feri.manfreda.Game2048;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.ScreenUtils;
import si.um.feri.manfreda.Game2048.assets.AssetDescriptors;
import si.um.feri.manfreda.Game2048.screen.IntroScreen;
import si.um.feri.manfreda.Game2048.config.GamePreferences;
import si.um.feri.manfreda.Game2048.manager.GameManager;
import com.badlogic.gdx.audio.Music;

public class Game2048 extends Game {

    private SpriteBatch batch;
    private AssetManager assetManager;
    private GameManager gameManager;
    private Music menuMusic;
    private Music gameplayMusic;
    private boolean gameplayActive = false;

    public AssetManager getAssetManager() {
        return assetManager;
    }

    public GameManager getGameManager() {
        return gameManager;
    }

    public GamePreferences getGamePreferences() {
        return gameManager.getPreferences();
    }

    @Override
    public void create() {
        batch = new SpriteBatch();
        assetManager = new AssetManager();
        gameManager = new GameManager();

        assetManager.load(AssetDescriptors.UI_SKIN);
        assetManager.load(AssetDescriptors.LIGHT_GAMEPLAY);
        assetManager.load(AssetDescriptors.DARK_GAMEPLAY);

        assetManager.load(AssetDescriptors.UI_FONT);

        assetManager.load(AssetDescriptors.CLICK_SOUND);
        assetManager.load(AssetDescriptors.MOVE_SOUND);
        assetManager.load(AssetDescriptors.MERGE_SOUND);
        assetManager.load(AssetDescriptors.WIN_SOUND);
        assetManager.load(AssetDescriptors.GAME_OVER_SOUND);

        assetManager.load(AssetDescriptors.MENU_MUSIC);
        assetManager.load(AssetDescriptors.GAMEPLAY_MUSIC);
        assetManager.load(AssetDescriptors.MERGE_EFFECT);

        assetManager.finishLoading();

        menuMusic = assetManager.get(AssetDescriptors.MENU_MUSIC);
        menuMusic.setLooping(true);
        menuMusic.setVolume(0.3f);

        gameplayMusic = assetManager.get(AssetDescriptors.GAMEPLAY_MUSIC);
        gameplayMusic.setLooping(true);
        gameplayMusic.setVolume(0.3f);

        // blokira izvajanje programa dokler se ne nalozijo vsi viri
        System.out.println("Vsi viri so uspesno nalozeni");

        setScreen(new IntroScreen(this));
    }

    public void setGameplayActive(boolean gameplayActive) {
        this.gameplayActive = gameplayActive;
        updateMusic();
    }

    public void updateMusic() {
        if (!getGamePreferences().isMusicEnabled()) {
            menuMusic.pause();
            gameplayMusic.pause();
            return;
        }

        if (gameplayActive) {
            menuMusic.stop();
            gameplayMusic.play();
        } else {
            gameplayMusic.stop();
            menuMusic.play();
        }
    }

    @Override
    public void dispose() {
        super.dispose();

        if (getScreen() != null) {
            getScreen().dispose();
        }

        batch.dispose();
        assetManager.dispose();
    }
}
