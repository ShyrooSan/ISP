package modele;
import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.util.Random;

public class Evaluator {
    private String parola;
    private String username;
    private Integer nrCereri = 0;
    private List<Cerere> cereri = new ArrayList<>();

    public Evaluator(String p, String u) {
        this.parola = p;
        this.username = u;
    }

    public static void incarcaEvaluatori(List<Evaluator> lista) {
        try (BufferedReader br = new BufferedReader(new FileReader("evaluatori.txt"))) {
            String linie;
            while ((linie = br.readLine()) != null) {
                String[] e = linie.split("\\|");
                if (e.length >= 2) lista.add(new Evaluator(e[1], e[0]));
            }
        } catch (IOException e) {
            System.out.println("Eroare evaluatori.");
        }
    }

    public TipCerere evaluareCerere(Cerere c) {
        if (c.getSuma() > 0) {
            c.setTipCerere(TipCerere.Aprobata);
            return TipCerere.Aprobata;
        } else {
            c.setTipCerere(TipCerere.Respinsa);
            return TipCerere.Respinsa;
        }
    }
    
    public TipCerere evaluareAleatorie(Cerere c) {
        Random rand = new Random();
        if (rand.nextBoolean()) {
            c.setTipCerere(TipCerere.Aprobata);
            return TipCerere.Aprobata;
        } else {
            c.setTipCerere(TipCerere.Respinsa); 
            return TipCerere.Respinsa;
        }
    }

    public void afisare() {
        System.out.println("Evaluator: " + username);
    }
}