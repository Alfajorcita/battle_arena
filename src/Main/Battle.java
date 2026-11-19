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
            return participant;
        } else {
            return opponent;
        }
    }


    public void startBattle() {
        Character currentPlayer = chooseFirstPlayer();
        int round = 1;

        while (participant.isAlive() && opponent.isAlive()) {
            System.out.println("____________________________________________________________________");
            System.out.println("ROUND " + round);

            // Gör två drag per runda (en för vardera spelare)
            for (int turn = 0; turn < 2; turn++) {
                Character defender = (currentPlayer == participant) ? opponent : participant;
                System.out.println("\n--- " + currentPlayer.getName() + "'s turn ---");
                int choice = (currentPlayer == participant) ? GameManager.turnMenu(scanner) : new Random().nextInt(1, 3);

                if (choice == 1) {
                    System.out.println(currentPlayer.getName() + " chose Attack");
                    int hpBefore = defender.getHp();
                    int damage = currentPlayer.attack();
                    defender.takeDamage(damage);
                    int actualDamage = hpBefore - defender.getHp();

                    currentPlayer.attackPrint(actualDamage);
                } else if (choice == 2) {
                    System.out.println(currentPlayer.getName() + " chose Specialability");
                    currentPlayer.specialAbility();
                }

                if (!defender.isAlive()) {
                    break;
                }
                currentPlayer = defender;
            }

            // Skriv ut bådas HP i slutet av rundan
            System.out.println("____________________________________________________________________");
            System.out.println(participant.getName() + " current HP: " + participant.getHp());
            System.out.println(opponent.getName() + " current HP: " + opponent.getHp());
            round++;
        }

        System.out.println("____________________________________________________________________");
        System.out.println("Battle ended");
        if (participant.isAlive()) {
            System.out.println("You win");
        } else {
            System.out.println("Computer win");
        }
        System.out.println("Game saved to file");
    }



}







