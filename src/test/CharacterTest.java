package test;

import characters.types.Water;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CharacterTest {

    @Test
    @DisplayName("Attack damage should be between minDamage and maxDamage, inclusive")
    void attackShouldReturnDamageWithinRange() {
        Water water = new Water("TestCharacter", 85, 8, 14);
        int damage = water.attack();

        assertTrue(damage >= 8);
        assertTrue(damage <= 14);

    }
}
    

