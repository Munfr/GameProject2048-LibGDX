package si.um.feri.manfreda.Game2048.config;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;

public class GamePreferences {
    private final Preferences preferences;

    public GamePreferences() {
        preferences = Gdx.app.getPreferences("2048Settings");
    }

    public boolean isDarkMode() {
        return preferences.getBoolean("darkMode", true);
    }

    public void setDarkMode(boolean darkMode) {
        preferences.putBoolean("darkMode", darkMode);
        preferences.flush();
    }

    public int getBoardSize() {
        return preferences.getInteger("boardSize", 4);
    }

    public void setBoardSize(int boardSize) {
        preferences.putInteger("boardSize", boardSize);
        preferences.flush();
    }

    public boolean isSoundEnabled() {
        return preferences.getBoolean("soundEnabled", true);
    }

    public void setSoundEnabled(boolean enabled) {
        preferences.putBoolean("soundEnabled", enabled);
        preferences.flush();
    }

    public boolean isMusicEnabled() {
        return preferences.getBoolean("musicEnabled", true);
    }

    public void setMusicEnabled(boolean enabled) {
        preferences.putBoolean("musicEnabled", enabled);
        preferences.flush();
    }
}
