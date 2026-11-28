package test;

import game.MatchResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MatchResultTest {

    @Test
    void shouldReturnMatchResultAsText() {

        String expected = "Karro (Coral) vs Computer (Pyro) | Winner: Karro | Rounds: 4";

        MatchResult result = new MatchResult("Karro", "Coral", "Computer", "Pyro", true, 4);

        String actual = result.formatResult();

        assertEquals(expected, actual);
    }
}


