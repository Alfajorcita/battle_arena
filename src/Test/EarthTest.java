package Test;

import Main.Character;
import Main.Earth;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EarthTest {

    private Earth terra;

    @BeforeEach
    void setUp(){
        terra = new Earth("Muddy", 50, 10, 15);

    }

    @Test
    void specialAbilityShouldReduceNextIncomingDamageCorrectly(){
        int startHp = terra.getHp();
        int incomingDamage = 20;

        terra.specialAbility();

        int remainingHp = terra.takeDamage(incomingDamage);

        assertTrue(remainingHp >= 35 && remainingHp <= 40);
        assertEquals(remainingHp, terra.getHp());
    }

    @Test
    void takeDamageWithoutShieldShouldDealFullDamage(){
        int remainingHp = terra.takeDamage(20);

        assertEquals(30, remainingHp);
    }

    @Test
    void shieldShouldResetAfterTakingDamage() {
        terra.specialAbility();
        terra.takeDamage(20);

        int hpAfterFirstHit = terra.getHp();

        terra.takeDamage(10);

        assertEquals(hpAfterFirstHit - 10, terra.getHp());
    }

}
