package Test;


import Main.Fire;
import Main.SpecialAbility;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class FireTest {

    private Fire pyro;

    @BeforeEach
    void setUp(){
        pyro = new Fire("Pyro", 100, 5, 15, SpecialAbility.FIRE_ESCAPE);
    }

    @Test
    public void shouldReturnEightyWhenTakesTwentyDamage(){
    pyro.takeDamage(20);

    assertEquals(80, pyro.getHp());
    }

}
