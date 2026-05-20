package modele;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;

public class Donator {
    private String nume;
    private String prenume;
    private String IBAN;
    private Integer venit;
    private boolean vreaChitanta; 
    private List<Donatie> donatii = new ArrayList<>();

    public Donator(String n, String p, String i, Integer v, boolean chitanta) {
        this.nume = n;
        this.prenume = p;
        this.IBAN = i;
        this.venit = v;
        this.vreaChitanta = chitanta;
    }

    public Donator() {}

    public static void incarcaDate(List<Donator> valizi, List<Donator> invalizi) {
        try (BufferedReader br = new BufferedReader(new FileReader("donatori.txt"))) {
            String linie;
            while ((linie = br.readLine()) != null) {
                String[] d = linie.split("\\|");
                if (d.length >= 6) {
                    boolean doresteChitanta = d[5].equalsIgnoreCase("DA");
                    Donator donator = new Donator(d[0], d[1], d[2], Integer.parseInt(d[3]), doresteChitanta);
                    
                    if (d[4].length() == 13) valizi.add(donator);
                    else invalizi.add(donator);
                }
            }
        } catch (IOException e) {
            System.out.println("Eroare la citirea donatorilor: " + e.getMessage());
        }
    }

    public void doneaza(Cerere c, int suma) {
        if (this.venit >= suma) {
            this.venit -= suma;
            c.adunaDonatie(suma);
            Donatie d = new Donatie(suma, this, c);
            donatii.add(d);
            
            System.out.println("Transfer realizat cu succes!");
            
            if (this.vreaChitanta) {
                d.genereazaChitanta();
            } else {
                System.out.println("(Donatorul a optat pentru a NU primi chitanta)");
            }
        } else {
            System.out.println("Fonduri insuficiente.");
        }
    }

public void alegeCaz(List<Cerere> cereri) {
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Selectati categoria:");
    TipCaz[] categorii = TipCaz.values();
    for (int i = 0; i < categorii.length; i++) {
        System.out.println(i + ". " + categorii[i]);
    }
    
    int optiuneCat = sc.nextInt();
    while(optiuneCat > categorii.length || optiuneCat<0) {
     System.out.println("Index gresit! Introduceti altu");
      optiuneCat = sc.nextInt();
    }
    TipCaz categorieSelectata = categorii[optiuneCat];

    List<Cerere> filtrate = new ArrayList<>();
    for (Cerere c : cereri) {
        if (c.getCaz() == categorieSelectata) {
            filtrate.add(c);
        }
    }

    if (filtrate.isEmpty()) {
        System.out.println("Nu sunt cazuri disponibile.");
        return;
    }

    System.out.println("Cazuri din categoria " + categorieSelectata + ":");
    for (int i = 0; i < filtrate.size(); i++) {
        System.out.print(i + ". ");
        filtrate.get(i).afisare();
    }

    System.out.print("Selectati indexul cazului: ");
    int indexCaz = sc.nextInt();

    if (indexCaz >= 0 && indexCaz < filtrate.size()) {
        System.out.print("Suma donata: ");
        int suma = sc.nextInt();

        Donatie d = new Donatie(suma, this, filtrate.get(indexCaz));
        donatii.add(d);
        System.out.println("Donatie realizata!");
    }
}

    public void afisare() {
        System.out.println("Donator: " + nume + " " + prenume + " | Venit: " + venit + " | Chitanta: " + (vreaChitanta ? "DA" : "NU"));
    }
    
 
    public String getNumeComplet() { return nume + " " + prenume; }
    public String getNume() { return nume; }
    public String getPrenume() { return prenume; }
    public Integer getVenit() { return venit; }
    public void setVenit(Integer s)
    	{
    	this.venit=s;}
    	}