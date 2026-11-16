package Main;
import java.util.Random;
import java.util.logging.Logger;

public class Battle {
    private static final Logger logger = Logger.getLogger(Battle.class.getName());

    private Character participant;
    private Character opponent;

    public Battle(Character participant, Character opponent) {
        this.participant = participant;
        this.opponent = opponent;
    }

    public Character chooseFirstPlayer() { //choose random who starts
        Random random = new Random();
        int randomCharacter = random.nextInt(2);

        if (randomCharacter == 0) {
            return participant;
        } else {
            return opponent;
        }
    }

    public void startBattle() {

        Character currentPlayer = chooseFirstPlayer(); //currentPlayer can be the user or the opponent (computer).

        while (participant.isAlive() && opponent.isAlive()) {

            Character defender;

            if (currentPlayer == participant) {
                defender = opponent;
            } else {
                defender = participant;
            }

            int damage = currentPlayer.attack();//Calcula el dano

            defender.takeDamage(damage);  // Apply damage

            System.out.println(currentPlayer.getName()
                    + " causes " + damage
                    + " damage. " + defender.getName() + " has "
                    + defender.getHp() + " HP left.");
            //Defender: representerar character som tar emot attacken, oavsett om det är användaren eller datorn.

            if (!defender.isAlive()) { //kontrolerar om charactererna lever. True när defender död
                break;
            }
            // Switch turns
            currentPlayer = defender;
        }
        logger.info("Battle has ended.");
        logger.info(currentPlayer.getName() + " wins the battle!");
    }
}







