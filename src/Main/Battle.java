package Main;
import java.util.Random;
import java.util.logging.Logger;
import java.util.Scanner;

public class Battle {
    private static final Logger logger = Logger.getLogger(Battle.class.getName());

    private Character participant;
    private Character opponent;
    private Scanner scanner; // vi behöver ha tillgång till samma Scanner som GameManager använder
// för att läsa vad spelaren har valt.

    public Battle(Character participant, Character opponent, Scanner scanner) {
        this.participant = participant;
        this.opponent = opponent;
        this.scanner = scanner; // scanner: tar emot samma Scanner-objekt som GameManager använder.
        // this.scanner = scanner; sparar Scanner-objektet i ett attribut i klassen Battle.
    }

    public Character chooseFirstPlayer() { //choose random who starts
        Random random = new Random();
        int randomCharacter = random.nextInt(2);

        if (randomCharacter == 0) {
            System.out.println("You start!");
            return participant;
        } else {
            System.out.println("Your opponent starts!");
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

            int choice;

            if (currentPlayer == participant) { // Om det är spelarens tur: turnMenu() returnerar spelarens val.
                choice = GameManager.turnMenu(scanner);
            } else {
                choice = new Random().nextInt(1, 3); // Om det är datorns tur: Random genererar ett slumpmässigt tal mellan 1 och 2.
            }

            if (choice == 1) { // choice == 1: karaktären attackerar och försvararen tar skada.
                // Normal attack
                int hpBefore = defender.getHp();
                int damage = currentPlayer.attack();
                defender.takeDamage(damage);

                int actualDamage = hpBefore - defender.getHp(); // actualDamage: beräknar hur mycket HP försvararen faktiskt förlorade,
                // med hänsyn till specialförmågor som Fire Escape och Earth Absorb.


                System.out.println(currentPlayer.getName()
                        + " causes " + actualDamage
                        + " damage. " + defender.getName()
                        + " has " + defender.getHp() + " HP left.");

            } else if (choice == 2) { // choice == 2: karaktären använder sin specialförmåga genom specialAbility().
                // Special Ability
                currentPlayer.specialAbility();
            }
            //Defender: representerar character som tar emot attacken, oavsett om det är användaren eller datorn.

            if (!defender.isAlive()) { //kontrolerar om charactererna lever. True när defender död
                break;
            }
            // Switch turns
            currentPlayer = defender;
        }
        logger.info("Battle has ended.");

        if (!participant.isAlive()) {
            System.out.println("Game over! Try again!");
            SoundFX sound_FX = new SoundFX();
            SoundFX.gameOverSound();
        } else {
            System.out.println("Congratulations! You won the battle!");
            SoundFX sound_FX = new SoundFX();
            SoundFX.winningSound();
        }
       // logger.info(currentPlayer.getName() + " wins the battle!");  // ta bort? /Karolina
}
}







