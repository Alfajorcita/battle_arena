package test;

import characters.abilities.EarthAbility;
import characters.types.Earth;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EarthTest {

    private Earth terra;

    @BeforeEach
    void setUp() {
        terra = new Earth("Muddy", 50, 10, 15);
    }

    @Test
    void specialAbilityShouldReduceIncomingDamageCorrectly() {
        int startHp = terra.getHp();
        int incomingDamage = 20;

        terra.specialAbility();
        terra.takeDamage(incomingDamage);

        int actualDamage = startHp - terra.getHp();
        int minExpectedDamage = incomingDamage - EarthAbility.MAX_DEFEND.getValue();
        int maxExpectedDamage = incomingDamage - EarthAbility.MIN_DEFEND.getValue();

        assertTrue(actualDamage >= minExpectedDamage && actualDamage <= maxExpectedDamage);
    }

    @Test
    void shieldShouldResetAfterTakingDamage() {
        terra.specialAbility();
        terra.takeDamage(20);

        int hpAfterFirstHit = terra.getHp();
        int secondAttackDamage = 10;

        terra.takeDamage(secondAttackDamage);

        assertEquals(hpAfterFirstHit - secondAttackDamage, terra.getHp());
    }


    @Test
    void takeDamageShouldNotHealWhenShieldIsGreaterThanDamage() {
        int startHp = terra.getHp();

        terra.specialAbility();
        terra.takeDamage(2);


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
