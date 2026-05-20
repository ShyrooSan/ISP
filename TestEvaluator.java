package testare;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import modele.*; 

class TestEvaluator {

    @Test
    void testEvaluareCerere() {
        Evaluator ev = new Evaluator("parola123", "admin");
        // > 0
        Cerere c1 = new Cerere(5000, "Asociatia", TipCerere.Neevaluat, "Descriere", TipCaz.Social);
        assertEquals(TipCerere.Aprobata, ev.evaluareCerere(c1), "Suma pozitiva trebuie aprobata");
        
        //  0
        Cerere c2 = new Cerere(0, "Asociatia", TipCerere.Neevaluat, "Descriere", TipCaz.Social);
        assertEquals(TipCerere.Respinsa, ev.evaluareCerere(c2), "Suma 0 trebuie respinsa");
        Cerere c = new Cerere(5000, "Asociatia", TipCerere.Neevaluat, "Desc", TipCaz.Social);
        
        assertNotEquals(TipCerere.Respinsa, ev.evaluareCerere(c), "Acest test va da fals: Suma > 0 ar trebui sa fie aprobata, nu respinsa!");
    }
    @Test
    void testEvaluareCerereRespinsa() {
        Evaluator e = new Evaluator("pass", "user");
        Cerere c = new Cerere(0, "B", TipCerere.Neevaluat, "D", TipCaz.Social);

        TipCerere rezultat = e.evaluareCerere(c);

        assertEquals(TipCerere.Respinsa, rezultat);
        assertEquals(TipCerere.Respinsa, c.getTipCerere());
    }
    @Test
    void testEvaluareCerereAprobata() {
        Evaluator e = new Evaluator("pass", "user");
        Cerere c = new Cerere(500, "B", TipCerere.Neevaluat, "D", TipCaz.Social);

        TipCerere rezultat = e.evaluareCerere(c);

        assertEquals(TipCerere.Aprobata, rezultat);
        assertEquals(TipCerere.Aprobata, c.getTipCerere());
    }
}