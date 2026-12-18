package si.um.feri.manfreda.Game2048.assets;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

public class AssetDescriptors {
    public static final AssetDescriptor<TextureAtlas> LIGHT_GAMEPLAY =
        new AssetDescriptor<>(AssetPaths.LIGHT_GAMEPLAY, TextureAtlas.class);

    public static final AssetDescriptor<TextureAtlas> DARK_GAMEPLAY =
        new AssetDescriptor<>(AssetPaths.DARK_GAMEPLAY, TextureAtlas.class);

    public static final AssetDescriptor<BitmapFont> UI_FONT =
        new AssetDescriptor<>(AssetPaths.UI_FONT, BitmapFont.class);

    public static final AssetDescriptor<Sound> CLICK_SOUND =
        new AssetDescriptor<>(AssetPaths.CLICK_SOUND, Sound.class);

    public static final AssetDescriptor<Sound> MOVE_SOUND =
        new AssetDescriptor<>(AssetPaths.MOVE_SOUND, Sound.class);

    public static final AssetDescriptor<Sound> MERGE_SOUND =
        new AssetDescriptor<>(AssetPaths.MERGE_SOUND, Sound.class);

    public static final AssetDescriptor<Sound> WIN_SOUND =
        new AssetDescriptor<>(AssetPaths.WIN_SOUND, Sound.class);

    public static final AssetDescriptor<Sound> GAME_OVER_SOUND =
        new AssetDescriptor<>(AssetPaths.GAME_OVER_SOUND, Sound.class);

    public static final AssetDescriptor<Music> MENU_MUSIC =
        new AssetDescriptor<>(AssetPaths.MENU_MUSIC, Music.class);

    public static final AssetDescriptor<Music> GAMEPLAY_MUSIC =
        new AssetDescriptor<>(AssetPaths.GAMEPLAY_MUSIC, Music.class);

    public static final AssetDescriptor<ParticleEffect> MERGE_EFFECT =
        new AssetDescriptor<>(AssetPaths.MERGE_EFFECT, ParticleEffect.class);

    public static final AssetDescriptor<Skin> UI_SKIN =
        new AssetDescriptor<>("skin/uiskin.json", Skin.class);

    private AssetDescriptors() {
    }
}
