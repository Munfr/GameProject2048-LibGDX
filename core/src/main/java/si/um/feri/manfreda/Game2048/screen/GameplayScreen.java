package si.um.feri.manfreda.Game2048.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import java.util.ArrayList;
import java.util.Arrays;

import si.um.feri.manfreda.Game2048.Game2048;
import si.um.feri.manfreda.Game2048.assets.AssetDescriptors;
import si.um.feri.manfreda.Game2048.assets.RegionNames;
import si.um.feri.manfreda.Game2048.config.GameConfig;

public class GameplayScreen extends ScreenAdapter {

    private final Game2048 game;

    private Stage stage;
    private TextureAtlas atlas;
    private Skin skin;

    private Sound clickSound;
    private Sound moveSound;
    private Sound mergeSound;

    private boolean darkMode;
    private String theme;

    private int boardSize;
    private int[][] board;

    public GameplayScreen(Game2048 game) {
        this.game = game;
    }

    @Override
    public void show() {
        darkMode = game.getGamePreferences().isDarkMode();
        theme = darkMode ? RegionNames.DARK : RegionNames.LIGHT;

        boardSize = game.getGamePreferences().getBoardSize();

        stage = new Stage(new FitViewport(
            GameConfig.WORLD_WIDTH,
            GameConfig.WORLD_HEIGHT
        ));

        atlas = game.getAssetManager().get(
            darkMode ? AssetDescriptors.DARK_GAMEPLAY
                : AssetDescriptors.LIGHT_GAMEPLAY
        );

        skin = game.getAssetManager().get(AssetDescriptors.UI_SKIN);

        clickSound = game.getAssetManager().get(AssetDescriptors.CLICK_SOUND);
        moveSound = game.getAssetManager().get(AssetDescriptors.MOVE_SOUND);
        mergeSound = game.getAssetManager().get(AssetDescriptors.MERGE_SOUND);

        Gdx.input.setInputProcessor(stage);

        board = new int[boardSize][boardSize];

        spawnTile();
        spawnTile();

        drawBoard();

        game.setGameplayActive(true);
    }

    private void spawnTile() {
        ArrayList<int[]> emptyCells = new ArrayList<>();

        // poisce vsa prazna polja
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                if (board[row][col] == 0) {
                    emptyCells.add(new int[]{row, col});
                }
            }
        }

        if (emptyCells.isEmpty()) {
            return;
        }

        // izbere nakljucno prazno polje
        int[] cell = emptyCells.get(
            MathUtils.random(0, emptyCells.size() - 1)
        );

        board[cell[0]][cell[1]] = 2;
    }

    private void drawBoard() {
        stage.clear();

        float boardWidth = 500f;
        float gap = 8f;
        float padding = 12f;

        float tileSize = (boardWidth - 2 * padding - (boardSize - 1) * gap) / boardSize;

        float startX = (GameConfig.WORLD_WIDTH - boardWidth) / 2;
        float startY = (GameConfig.WORLD_HEIGHT - boardWidth) / 2 + 40f;

        // ozadje igralne plosce
        Image boardBackground = new Image(
            atlas.findRegion(RegionNames.BOARD + theme)
        );

        boardBackground.setSize(boardWidth, boardWidth);
        boardBackground.setPosition(startX, startY);

        stage.addActor(boardBackground);

        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {

                int value = board[row][col];

                String regionName;

                if (value == 0) {
                    regionName = RegionNames.TILE_EMPTY + theme;
                } else {
                    regionName = "tile_" + value + theme;
                }

                Image tile = new Image(atlas.findRegion(regionName));

                tile.setSize(tileSize, tileSize);

                tile.setPosition(
                    startX + padding + col * (tileSize + gap),
                    startY + padding + (boardSize - 1 - row) * (tileSize + gap)
                );

                stage.addActor(tile);
            }
        }

        createBackButton(startY);
    }

    private void createBackButton(float boardY) {
        TextButton backButton = new TextButton("BACK", skin);

        backButton.setSize(280f, 60f);

        backButton.setPosition(
            (GameConfig.WORLD_WIDTH - backButton.getWidth()) / 2,
            boardY - backButton.getHeight() - 20f
        );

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

        stage.addActor(backButton);
    }

    private void move(int rowDirection, int colDirection) {
        boolean moved = false;
        boolean merged = false;

        for (int i = 0; i < boardSize; i++) {
            int[] oldLine = new int[boardSize];
            int[] newLine = new int[boardSize];

            ArrayList<Integer> values = new ArrayList<>();

            // prebere ploscice v smeri premikanja
            for (int j = 0; j < boardSize; j++) {
                int row = rowDirection == 0 ? i : (rowDirection < 0 ? j : boardSize - 1 - j);

                int col = colDirection == 0 ? i : (colDirection < 0 ? j : boardSize - 1 - j);

                oldLine[j] = board[row][col];

                if (board[row][col] != 0) {
                    values.add(board[row][col]);
                }
            }

            // zdruzevanje ploscic z enakimi vrednostmi
            int index = 0;

            for (int j = 0; j < values.size(); j++) {
                int value = values.get(j);

                if (j + 1 < values.size() &&
                    value == values.get(j + 1)) {

                    value *= 2;
                    j++;
                    merged = true;
                }

                newLine[index++] = value;
            }

            // preveri ali se je stanje spremenilo
            if (!Arrays.equals(oldLine, newLine)) {
                moved = true;
            }

            // zapise vrednosti nazaj v mrezo
            for (int j = 0; j < boardSize; j++) {
                int row = rowDirection == 0 ? i :
                    (rowDirection < 0 ? j : boardSize - 1 - j);

                int col = colDirection == 0 ? i :
                    (colDirection < 0 ? j : boardSize - 1 - j);

                board[row][col] = newLine[j];
            }
        }

        // ob uspesni potezi se doda novo ploscico
        if (moved) {
            spawnTile();
            drawBoard();

            if (game.getGamePreferences().isSoundEnabled()) {
                if (merged) {
                    mergeSound.play(0.5f);
                } else {
                    moveSound.play(0.5f);
                }
            }
        }
    }

    private void handleInput() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT)) {
            move(0, -1);
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)) {
            move(0, 1);
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
            move(-1, 0);
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)) {
            move(1, 0);
        }
    }

    @Override
    public void render(float delta) {
        if (darkMode) {
            ScreenUtils.clear(0.082f, 0.090f, 0.110f, 1f);
        } else {
            ScreenUtils.clear(0.91f, 0.88f, 0.83f, 1f);
        }

        handleInput();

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
