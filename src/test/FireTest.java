package test;


import characters.types.Fire;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FireTest {

    private Fire pyro;

    @BeforeEach
    void setUp() {
        pyro = new Fire("Pyro", 100, 5, 15);
    }

    @Test
    public void shouldReturnEightyWhenTakesTwentyDamage() {
        pyro.takeDamage(20);

        assertEquals(80, pyro.getHp());
    }

}
