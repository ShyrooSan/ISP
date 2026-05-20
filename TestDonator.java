package testare;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import modele.*;

class TestDonator {

    @Test
    void testCreareDonator() {
    	Donator d = new Donator("Popescu", "Ion", "RO123", 5000, true);
        assertEquals("Popescu", d.getNume(), "Numele donatorului nu a fost salvat corect");
        assertEquals("Ion", d.getPrenume(), "Prenumele donatorului nu a fost salvat corect");
        assertNotEquals("Ionescu", d.getNume(), "Acest test va da fals : Numele este Popescu, nu Ionescu!");
        assertTrue(d.getVenit() > 0, "Venitul donatorului ar trebui sa fie mai mare decat 0");
    }
    
    @Test
    void testDonatie() {
        Donator d = new Donator("Popescu", "Ion", "RO123", 1000, true);
        Cerere c = new Cerere(500, "B", TipCerere.Neevaluat, "D", TipCaz.Social);

        d.doneaza(c, 300);

        assertEquals(700, d.getVenit());
        assertEquals(300, c.getSumaStransa());
    }
    @Test
    void testFonduriInsuficiente() {
        Donator d = new Donator("Popescu", "Ion", "RO123", 200, true);
        Cerere c = new Cerere(500, "Beneficiar", TipCerere.Neevaluat, "Desc", TipCaz.Social);

        d.doneaza(c, 300);

        assertEquals(200, d.getVenit());
        assertEquals(0, c.getSumaStransa());
        }
}