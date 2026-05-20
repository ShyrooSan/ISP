package modele;

public class Beneficiar extends Donator {

    private String IBAN;
    private TipCaz tipCaz;
    private Integer IDCerere;
    private String Nume;

    private Cerere cerere;

    public Beneficiar(String n, String ib, Integer id, TipCaz tc) {
        super();

        if (n == null || n.isBlank()) {
            throw new IllegalArgumentException("Beneficiar invalid");
        }
        if (ib == null || ib.isBlank()) {
            throw new IllegalArgumentException("IBAN invalid");
        }

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID invalid");
        }

        if (tc == null) {
            throw new IllegalArgumentException("Tip caz invalid");
        }

        this.Nume = n;
        this.IBAN = ib;
        this.IDCerere = id;
        this.tipCaz = tc;
    }

    public void afisare() {

        System.out.println("Date Beneficiar:");
        System.out.println("Nume : " + Nume);
        System.out.println("IBAN: " + IBAN);
        System.out.println("Tip caz: " + tipCaz.getDesc());
        System.out.println("ID cerere: " + IDCerere);

        if (cerere != null) {
            System.out.println("Cerere:");
            cerere.afisare();
        } else {
            System.out.println("Nu exista cerere asociata.");
        }
    }


    public String getIBAN() {
        return IBAN;
    }

    public TipCaz getTipCaz() {
        return tipCaz;
    }

    public Integer getIDCerere() {
        return IDCerere;
    }

    public String getNume() {
        return Nume;
    }

    public Cerere getCerere() {
        return cerere;
    }


    public void setCerere(Cerere cerere) {
        this.cerere = cerere;
    }
}