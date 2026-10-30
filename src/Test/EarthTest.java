package Test;

import Main.Earth;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class EarthTest {

    private Earth terra;

    @BeforeEach
    void setUp(){
        terra = new Earth();
    }

    @Test
     void attackShouldreturnRandomDamage(){

        int damage = terra.attack();

        assertTrue(damage>=10);
        assertTrue(damage<=15);
    }

}
