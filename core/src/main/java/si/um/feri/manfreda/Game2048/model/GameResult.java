package si.um.feri.manfreda.Game2048.model;

public class GameResult {
    private String playerName;
    private int score;
    private int boardSize;

    public GameResult() {
    }

    public GameResult(String playerName, int score, int boardSize) {
        this.playerName = playerName;
        this.score = score;
        this.boardSize = boardSize;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getScore() {
        return score;
    }

    public int getBoardSize() {
        return boardSize;
    }
}
