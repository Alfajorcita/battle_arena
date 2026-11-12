package Test;

import Main.Earth;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CharacterTest {

    private Character character;

    @Test
    void takeDamageShouldReturnCorrectDamage() {

        Earth earth = new Earth("Muddy", 50, 5, 10);

        earth.takeDamage(10);

        assertEquals(40, earth.getHp());

    }

}
