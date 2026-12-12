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

public class Game2048 extends Game {

    private SpriteBatch batch;
    private AssetManager assetManager;

    public AssetManager getAssetManager() {
        return assetManager;
    }

    @Override
    public void create() {
        batch = new SpriteBatch();
        assetManager = new AssetManager();

        assetManager.load(AssetDescriptors.UI_SKIN);
        assetManager.load(AssetDescriptors.LIGHT_GAMEPLAY);
        assetManager.load(AssetDescriptors.DARK_GAMEPLAY);

        assetManager.load(AssetDescriptors.UI_FONT);

        assetManager.load(AssetDescriptors.CLICK_SOUND);
        assetManager.load(AssetDescriptors.MOVE_SOUND);
        assetManager.load(AssetDescriptors.MERGE_SOUND);
        assetManager.load(AssetDescriptors.WIN_SOUND);
        assetManager.load(AssetDescriptors.GAME_OVER_SOUND);

        assetManager.load(AssetDescriptors.BACKGROUND_MUSIC);
        assetManager.load(AssetDescriptors.MERGE_EFFECT);

        assetManager.finishLoading();

        // blokira izvajanje programa dokler se ne nalozijo vsi viri
        System.out.println("Vsi viri so uspesno nalozeni");

        setScreen(new IntroScreen(this));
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
