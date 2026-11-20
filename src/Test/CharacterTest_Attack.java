package Test;

import characters.abilities.SpecialAbility;
import characters.types.Water;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CharacterTest_Attack {

    @Test
    @DisplayName("Attack should return random damage between minDamage and maxDamage")
    void attackShouldReturnRandomDamageWithinRange() {
        Water water = new Water("TestCharacter", 85, 8, 14, SpecialAbility.HEALING_TIDE);
        int damage=water.attack();

        assertTrue(damage>=8);
        assertTrue(damage<=14);

    }
}
    

