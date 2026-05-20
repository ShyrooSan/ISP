package testare;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import modele.*;

class TestCerere {

    @Test
    void testGenerareAutomataID() {

        Cerere c1 = new Cerere(1000, "Beneficiar 1", TipCerere.Neevaluat, "Descriere 1", TipCaz.Social);
        Cerere c2 = new Cerere(2000, "Beneficiar 2", TipCerere.Neevaluat, "Descriere 2", TipCaz.Cultural);


        assertEquals(c1.getIDCerere() + 1, c2.getIDCerere(), "ID-urile generate automat trebuie sa fie consecutive");
        assertNotEquals(c1.getIDCerere() + 5, c2.getIDCerere(), "Acest test va da fals: ID-ul creste cu 1, nu cu 5!");
    }


@Test
void testIDUnic() {
    Cerere c1 = new Cerere(1, "A", TipCerere.Neevaluat, "D", TipCaz.Social);
    Cerere c2 = new Cerere(1, "B", TipCerere.Neevaluat, "D", TipCaz.Social);

    assertNotEquals(c1.getIDCerere(), c2.getIDCerere());
}
@Test
void testCerereNepublicataInitial() {
    Cerere c = new Cerere(
        500,
        "Ana",
        TipCerere.Neevaluat,
        "Desc",
        TipCaz.Cultural
    );

    assertFalse(c.isPublicata());
}
@Test
void testDonatieNegativa() {
    Cerere c = new Cerere(
        1000,
        "Ion",
        TipCerere.Neevaluat,
        "Desc",
        TipCaz.Social
    );

    assertThrows(
        IllegalArgumentException.class,
        () -> c.adunaDonatie(-50)
    );
}

}