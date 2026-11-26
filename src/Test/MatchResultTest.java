package Test;

import game.Battle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MatchResultTest {

        @Test
        void shouldReturnMatchResultAsText() {

            //Arrage : Vilken text vi förväntar oss
            String expected = "Karro (Coral) vs Computer (Pyro) | Winner: Karro | Rounds: 4";

            // Act – kör metoden med matchens parametrar, vi har egna påhittade
            String actual = Battle.matchResult("Karro", "Coral", "Computer", "Pyro", "Karro", 4);

            // Assert – jämför
            assertEquals(expected, actual);
        }

        }


