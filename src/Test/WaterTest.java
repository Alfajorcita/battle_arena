package Test;

import Main.Ability;
import Main.Water;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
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
    void specialAbilityShouldNotHealAboveMaxHP() {
        Water coral = new Water();
        coral.sethp(83);

        int returnedhp = coral.specialAbility();

        assertEquals(85, coral.getHp());
        assertEquals(85, returnedhp);
    }

}

