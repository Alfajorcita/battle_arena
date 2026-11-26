package Test;

import game.MatchResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MatchResultTest {

        @Test
        void shouldReturnMatchResultAsText() {

            //Arrage : Vilken text vi förväntar oss
            String expected = "Karro (Coral) vs Computer (Pyro) | Winner: Karro | Rounds: 4";

            // Act – kör metoden med matchens parametrar, vi har egna påhittade
            MatchResult result = new MatchResult("Karro", "Coral", "Computer", "Pyro", true, 4);

            String actual = result.formatResult();

            // Assert – jämför
            assertEquals(expected, actual);
        }

        }


