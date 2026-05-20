package modele;

public class Donatie {
    private Integer suma;
    private Donator donator;
    private Cerere cerere;

    public Donatie(Integer s, Donator d, Cerere c) {
        suma = s;
        donator = d;
        cerere = c;
    }

    public void afisare() {
        System.out.println("Detalii Donatie");
        System.out.println("Suma donata:" + suma);
        donator.afisare();
        cerere.afisare();
    }
    
  
    public void genereazaChitanta() {
        System.out.println("\n================ CHITANTA ================");
        System.out.println("Donator: " + donator.getNumeComplet());
        System.out.println("Beneficiar: " + cerere.getNumeBeneficiar());
        System.out.println("Suma Transferata: " + suma + " RON");
        System.out.println("==========================================\n");
    }

    public Integer getSuma() { return suma; }
    public Cerere getCerere() { return cerere; }
}