package test;

import characters.types.Water;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WaterTest {

    private Water coral;

    @BeforeEach
    void setup() {
        coral = new Water("Water", 85, 4, 15);
    }

    @Test
    void specialAbilityShouldNotHealAboveMaxHP() {
        coral.takeDamage(3);

        coral.specialAbility();

        assertEquals(85, coral.getHp());

    }

}






