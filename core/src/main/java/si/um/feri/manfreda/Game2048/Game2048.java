package si.um.feri.manfreda.Game2048;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import si.um.feri.manfreda.Game2048.assets.AssetDescriptors;

public class Game2048 extends ApplicationAdapter {

    private SpriteBatch batch;
    private AssetManager assetManager;

    @Override
    public void create() {
        batch = new SpriteBatch();
        assetManager = new AssetManager();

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

        System.out.println("Vsi viri so uspesno nalozeni");
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
    }

    @Override
    public void dispose() {
        batch.dispose();
        assetManager.dispose();
    }
}
