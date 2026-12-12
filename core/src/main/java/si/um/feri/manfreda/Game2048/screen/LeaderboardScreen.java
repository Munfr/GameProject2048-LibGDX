package si.um.feri.manfreda.Game2048.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.audio.Sound;

import si.um.feri.manfreda.Game2048.Game2048;
import si.um.feri.manfreda.Game2048.assets.AssetDescriptors;
import si.um.feri.manfreda.Game2048.config.GameConfig;

public class LeaderboardScreen extends ScreenAdapter {
    private final Game2048 game;

    private Stage stage;
    private Skin skin;
    private Sound clickSound;

    public LeaderboardScreen(Game2048 game) {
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

        clickSound = game.getAssetManager().get(
            AssetDescriptors.CLICK_SOUND
        );

        Gdx.input.setInputProcessor(stage);

        createLeaderboard();
    }

    private void createLeaderboard() {

        // glavna tabela
        Table table = new Table();
        table.setFillParent(true);
        table.center();

        // naslov
        Label title = new Label("LEADERBOARD", skin, "title");
        title.setFontScale(1.3f);

        table.add(title).colspan(3).padBottom(10);
        table.row();

        // podnaslov
        Label subtitle = new Label("Top players", skin, "white");

        table.add(subtitle).colspan(3).padBottom(35);
        table.row();

        // glava tabele
        table.add(new Label("#", skin)).width(60).left();
        table.add(new Label("PLAYER", skin)).width(240).left();
        table.add(new Label("SCORE", skin)).width(140).right();

        table.row().padTop(20);

        // hardcoded rezultati
        addPlayerRow(table, 1, "Luka", 24580);
        addPlayerRow(table, 2, "Maj", 18420);
        addPlayerRow(table, 3, "Matija", 15360);
        addPlayerRow(table, 4, "Alex", 9840);
        addPlayerRow(table, 5, "David", 6120);

        // back gumb
        TextButton backButton = new TextButton("BACK", skin);

        table.add(backButton)
            .colspan(3)
            .size(280, 60)
            .padTop(35);

        stage.addActor(table);

        // poslusalec za zaznavanje klikan a back
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                clickSound.play(0.5f);

                game.setScreen(new MenuScreen(game));
                dispose();
            }
        });
    }

    private void addPlayerRow(Table table, int rank, String name, int score) {

        // gradniki za posamezne igralce
        Label rankLabel = new Label(rank + ".", skin, "white");
        Label nameLabel = new Label(name, skin, "white");
        Label scoreLabel = new Label(String.valueOf(score), skin);

        // dodajanje podatkov v tri stolpce
        table.add(rankLabel).width(60).left().padBottom(15);
        table.add(nameLabel).width(240).left().padBottom(15);
        table.add(scoreLabel).width(140).right().padBottom(15);

        table.row();
    }

    @Override
    public void render(float delta) {

        ScreenUtils.clear(0.082f, 0.090f, 0.110f, 1f);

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
