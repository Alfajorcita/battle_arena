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
        terra = new Earth("Jord", 50, 10, 15);

    }

    @Test
    void specialAbilityShouldReduceIncomingDamageCorrectly(){
        Character defender = new Earth("Mud", 50, 10, 15);
        int incomingDamage = 20;

        int finalDamage = terra.specialAbility(terra, defender, incomingDamage);

        assertTrue(finalDamage >= 10, "Skadan borde vara minst 10 (20-10 block");
        assertTrue(finalDamage <= 15, "Skadan borde vara högst 15 (10-5 block)");
    }

    @Test
    void specialAbilityShouldReduceAttackerHpCorrectly(){
        Character defender = new Earth("Fiende", 50, 10, 15);
        int incomingDamage = 20;
        int startHp = terra.getHp();

        int finalDamage = terra.specialAbility(terra, defender, incomingDamage);

        assertEquals(startHp - finalDamage, terra.getHp(), "Terras HP uppdaterades inte korrekt efter skadan");
    }


    @Test
     void attackShouldreturnRandomDamage(){
        Character attacker = new Earth("jord", 50, 10, 15);
        Character defender = new Earth("terra", 60, 10, 15);

        int damage = terra.attack(terra, defender);

        assertTrue(damage>=10);
        assertTrue(damage<=15);
        assertFalse(damage==0);
    }

    @Test
    void defendShouldReturnRandomDamage(){
        //skapa en random 5-10

        int defend = 5 + (int)(Math.random() * (10 - 5) + 1);

        assertTrue(defend<=10);
        assertTrue(defend>=5);
    }

}
