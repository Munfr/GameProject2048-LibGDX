package si.um.feri.manfreda.Game2048.manager;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonWriter;

import si.um.feri.manfreda.Game2048.model.GameResult;
import si.um.feri.manfreda.Game2048.config.GamePreferences;

public class GameManager {

    private final GamePreferences preferences;
    private final Json json;
    private final FileHandle resultsFile;

    private Array<GameResult> results;

    public GameManager() {
        preferences = new GamePreferences();

        json = new Json();
        json.setOutputType(JsonWriter.OutputType.json);
        json.setTypeName(null);

        resultsFile = Gdx.files.local("results.json");

        System.out.println(resultsFile.file().getAbsolutePath());

        results = new Array<>();

        loadResults();
    }

    public GamePreferences getPreferences() {
        return preferences;
    }

    public Array<GameResult> getResults() {
        return results;
    }

    public void addResult(GameResult result) {
        results.add(result);
        sortResults();
        saveResults();
    }

    public void saveResults() {
        resultsFile.writeString(
            json.prettyPrint(results), false
        );
    }

    public void loadResults() {
        if (resultsFile.exists()) {
            results = json.fromJson(
                Array.class,
                GameResult.class,
                resultsFile
            );
        } else {
            generateResults();
            saveResults();
        }

        sortResults();
    }

    private void sortResults() {
        results.sort(
            (a, b) -> Integer.compare(
                b.getScore(), a.getScore()
            )
        );
    }

    private void generateResults() {
        for (int boardSize = 3; boardSize <= 5; boardSize++) {

            for (int i = 0; i < 20; i++) {

                int score = (20000 - i * 850) * (boardSize - 2);

                results.add(new GameResult(
                    "Player " + (i + 1),
                    score,
                    boardSize
                ));
            }
        }
    }

    public Array<GameResult> getResultsByBoardSize(int boardSize) {

        Array<GameResult> filteredResults = new Array<>();

        // filtriranje rezultatov glede na velikost mreze
        for (GameResult result : results) {

            if (result.getBoardSize() == boardSize) {
                filteredResults.add(result);
            }
        }

        return filteredResults;
    }
}
