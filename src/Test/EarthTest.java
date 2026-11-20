package Test;

import characters.types.Earth;
import characters.abilities.ShieldStats;
import characters.abilities.SpecialAbility;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EarthTest {

    private Earth terra;

    @BeforeEach
    void setUp(){
        terra = new Earth("Muddy", 50, 10, 15, SpecialAbility.EARTH_ABSORB);

    }

    @Test
    void specialAbilityShouldReduceIncomingDamageCorrectly(){
        int startHp = terra.getHp();
        int incomingDamage = 20;

        terra.specialAbility();
        terra.takeDamage(incomingDamage);

        int actualDamage = startHp - terra.getHp();
        int minExpectedDamage = incomingDamage - ShieldStats.MAX_DEFEND.getValue(); // 20 - 10 = 10
        int maxExpectedDamage = incomingDamage - ShieldStats.MIN_DEFEND.getValue(); // 20 - 5 = 15

        assertTrue(actualDamage >= minExpectedDamage && actualDamage <= maxExpectedDamage);
    }

    @Test
    void sheildShouldResetAfterTakingDamage(){
        terra.specialAbility();
        terra.takeDamage(20); // Första attacken absorberas delvis av skölden

        int hpAfterFirstHit = terra.getHp();
        int secondAttackDamage = 10;

        terra.takeDamage(secondAttackDamage); // Andra attacken ska ge full skada

        assertEquals(hpAfterFirstHit - secondAttackDamage, terra.getHp());
    }


    @Test
    void takeDamageShouldNotHealWhenShieldIsGreaterThanDamage() {
        int startHp = terra.getHp();

        terra.specialAbility(); // Ger minst 5 i sköld
        terra.takeDamage(2);    // Skadan är lägre än skölden

        // Kontrollera att HP inte har ökat (actualDamage blev 0)
        assertEquals(startHp, terra.getHp());
    }

    @Test
    void attackShouldReturnDamageWithinRange() {
        for (int i = 0; i < 50; i++) {
            int damage = terra.attack();
            assertTrue(damage >= 10 && damage <= 15);
        }
    }

    @Test
    void isAliveShouldReturnFalseWhenHpReachesZero() {
        terra.takeDamage(50);

        assertEquals(0, terra.getHp());
        assertFalse(terra.isAlive());
    }

}
