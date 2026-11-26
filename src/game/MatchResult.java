package game;

public class MatchResult {


    private final String userName;
    private final String playerCharacter;
    private final String opponentCharacter;
    private final String winner;
    private final int rounds;

    public MatchResult(String userName, String playerCharacter, String opponentCharacter, String winner, int rounds) {
        this.userName = userName;
        this.playerCharacter = playerCharacter;
        this.opponentCharacter = opponentCharacter;
        this.winner = winner;
        this.rounds = rounds;
    }

    public String getUserName() {
        return userName;
    }

    public String getPlayerCharacter() {
        return playerCharacter;
    }

    public String getOpponentCharacter() {
        return opponentCharacter;
    }

    public String getWinner() {
        return winner;
    }

    public int getRounds() {
        return rounds;
    }


}



