package game;

public class MatchResult {

    private final String playerName;
    private final String characterName;
    private final String computerName;
    private final String computerCharacter;
    private final boolean playerWon;
    private final int round;

    public MatchResult(String playerName, String characterName, String computerName, String computerCharacter, boolean playerWon, int round) {
        this.playerName = playerName;
        this.characterName = characterName;
        this.computerName = computerName;
        this.computerCharacter = computerCharacter;
        this.playerWon = playerWon;
        this.round = round;
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getCharacterName() {
        return characterName;
    }

    public String getComputerName() {
        return computerName;
    }

    public String getComputerCharacter() {
        return computerCharacter;
    }

    public boolean isPlayerWon() {
        return playerWon;
    }

    public int getRound() {
        return round;
    }

    public String getWinner() {
        return playerWon ? playerName : computerName;
    }

    public String getWinnerCharacter() {
        return playerWon ? characterName : computerCharacter;
    }


    public String formatResult() {
        return playerName + " (" + characterName + ") vs "
                + computerName + " (" + computerCharacter + ")"
                + " | Winner: " + getWinner()
                + " | Rounds: " + round;
    }
}




