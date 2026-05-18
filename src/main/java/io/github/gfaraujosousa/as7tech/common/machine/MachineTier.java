package io.github.gfaraujosousa.as7tech.common.machine;

public enum MachineTier {
    BASIC("basic", 1),
    INDUSTRIAL("industrial", 2),
    ADVANCED("advanced", 3),
    END_GAME("end_game", 4),
    STELLAR("stellar", 5);

    private final String serializedName;
    private final int progressionLevel;

    MachineTier(String serializedName, int progressionLevel) {
        this.serializedName = serializedName;
        this.progressionLevel = progressionLevel;
    }

    public String serializedName() {
        return this.serializedName;
    }

    public int progressionLevel() {
        return this.progressionLevel;
    }
}
