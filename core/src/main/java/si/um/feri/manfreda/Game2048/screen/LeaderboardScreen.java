package si.um.feri.manfreda.Game2048.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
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
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.utils.Array;
import si.um.feri.manfreda.Game2048.model.GameResult;
import com.badlogic.gdx.scenes.scene2d.ui.SelectBox;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.Actor;

import si.um.feri.manfreda.Game2048.Game2048;
import si.um.feri.manfreda.Game2048.assets.AssetDescriptors;
import si.um.feri.manfreda.Game2048.config.GameConfig;

public class LeaderboardScreen extends ScreenAdapter {
    private final Game2048 game;

    private Stage stage;
    private Skin skin;
    private Sound clickSound;
    private Table resultsTable;
    private SelectBox<Integer> boardSizeSelect;

    private boolean darkMode;

    public LeaderboardScreen(Game2048 game) {
        this.game = game;
    }

    @Override
    public void show() {

        darkMode = game.getGamePreferences().isDarkMode();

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
        title.setColor(darkMode ? Color.WHITE : Color.BLACK);

        table.add(title).colspan(3).padBottom(10).padTop(10);
        table.row();

        // podnaslov
        Label subtitle = new Label("Top players", skin, "white");
        subtitle.setColor(darkMode ? Color.WHITE : Color.BLACK);

        table.add(subtitle).colspan(3).padBottom(20);
        table.row();

        // izbira velikosti mreze
        boardSizeSelect = new SelectBox<>(skin);
        boardSizeSelect.setItems(3, 4, 5);
        boardSizeSelect.setSelected(
            game.getGamePreferences().getBoardSize()
        );

        table.add(boardSizeSelect)
            .colspan(3)
            .width(150)
            .padBottom(25);

        table.row();

        // glava tabele
        table.add(new Label("#", skin)).width(60).left();
        table.add(new Label("PLAYER", skin)).width(240).left();
        table.add(new Label("SCORE", skin)).width(140).right();

        table.row();

        // tabela za rezultate
        resultsTable = new Table();
        resultsTable.top();

        // prikaz rezultatov
        updateLeaderboard();

        // omogocimo navpicno pomikanje
        ScrollPane scrollPane = new ScrollPane(resultsTable);
        scrollPane.setScrollingDisabled(true, false);

        table.add(scrollPane)
            .colspan(3)
            .width(440)
            .height(185) // omeji st prikazanih igralcev na 5
            .padTop(20);

        table.row();

        // back gumb
        TextButton backButton = new TextButton("BACK", skin);

        table.add(backButton)
            .colspan(3)
            .size(280, 60)
            .padTop(0);

        stage.addActor(table);

        // poslusalec za spremembo velikosti mreze
        boardSizeSelect.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                updateLeaderboard();
                scrollPane.setScrollY(0);
            }
        });

        // poslusalec za klik na back
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {

                if (game.getGamePreferences().isSoundEnabled()) {
                    clickSound.play(0.5f);
                }

                game.setScreen(new MenuScreen(game));
                dispose();
            }
        });
    }

    private void updateLeaderboard() {

        // odstranimo prejsnje rezultate iz tabele
        resultsTable.clear();

        // pridobimo izbrano velikost mreze
        int boardSize = boardSizeSelect.getSelected();

        // pridobimo filtrirane rezultate
        Array<GameResult> results =
            game.getGameManager().getResultsByBoardSize(boardSize);

        // prikazemo rezultate
        for (int i = 0; i < results.size; i++) {

            GameResult result = results.get(i);

            addPlayerRow(
                resultsTable,
                i + 1,
                result.getPlayerName(),
                result.getScore()
            );
        }
    }

    private void addPlayerRow(Table table, int rank, String name, int score) {

        // gradniki za posamezne igralce
        Label rankLabel = new Label(rank + ".", skin, "white");
        Label nameLabel = new Label(name, skin, "white");
        Label scoreLabel = new Label(String.valueOf(score), skin);

        nameLabel.setColor(darkMode ? Color.WHITE : Color.BLACK);
        rankLabel.setColor(darkMode ? Color.WHITE : Color.BLACK);

        // dodajanje podatkov v tri stolpce
        table.add(rankLabel).width(60).left().padBottom(15);
        table.add(nameLabel).width(240).left().padBottom(15);
        table.add(scoreLabel).width(140).right().padBottom(15);

        table.row();
    }

    @Override
    public void render(float delta) {
        if (darkMode) {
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
