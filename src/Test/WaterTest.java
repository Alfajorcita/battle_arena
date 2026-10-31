package Test;

import Main.Ability;
import Main.Water;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WaterTest {

    private Water coral;

    @BeforeEach
    void setup(){
        coral = new Water();
    }

    @AfterEach
    void tearDown(){
        // tex rensa filer efter varje test case
    }

    @Test
    @DisplayName("When HP <=20, special ability is activated")
    void specialAbilityShouldActivateWhenHpIs20OrLess() {
        coral.setHP(20);

        int damage = coral.specialAbility();

        assertEquals(Ability.HYDROSTRIKE.getSpecialDamage(), damage);
    }

}

