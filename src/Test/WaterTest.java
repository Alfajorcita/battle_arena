package Test;

import characters.abilities.SpecialAbility;
import characters.types.Water;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class WaterTest {

    private Water coral;

    @BeforeEach
    void setup() {
        coral = new Water("Water", 85, 4, 15, SpecialAbility.HEALING_TIDE);
    }

    @AfterEach
    void tearDown() {
        // tex rensa filer efter varje test case
    }

    @Test
    void specialAbilityShouldNotHealAboveMaxHP() {
        coral.takeDamage(3);

        coral.specialAbility();

        assertEquals(85, coral.getHp());

    }

}






