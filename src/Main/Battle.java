package Main;

import java.util.Random;

public class Battle {

   private Character participant;
   private Character opponent;

    public Battle(Character participant, Character opponent) {
        this.participant = participant;
        this.opponent = opponent;
    }

    public Character chooseFirstPlayer() {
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

                if (currentPlayer == participant) {

                    int damage = currentPlayer.attack();

                    opponent.takeDamage(damage);

                    System.out.println(currentPlayer.getName() + " causes " + damage
                            + " damage. " + opponent.getName() + " has "
                            + opponent.getHp() + " HP left.");

                }
            }
        }

    }





