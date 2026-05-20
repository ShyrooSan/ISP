package modele;

import java.util.List;
import java.util.Scanner;
import java.io.*;

public class Cerere {
    private static int contorIDGlobal = 0;

    private Integer suma;
    private Integer sumaStransa = 0;
    private String numeBeneficiar;
    private TipCerere tipCerere;
    private Integer IDCerere;
    private String descriere;
    private TipCaz tipCaz;
    private String ibanBeneficiar = "Nesetat";
    private boolean estePublicata = false;

    public Cerere(Integer s, String nb, TipCerere tc, String desc, TipCaz tcz) {
        this.suma = s;
        this.numeBeneficiar = nb;
        this.tipCerere = tc;
        this.descriere = desc;
        this.tipCaz = tcz;
        this.IDCerere = ++contorIDGlobal;
    }

    public static void proceseazaCereri(List<Cerere> aprobate, List<Cerere> respinse, Evaluator ev) {
        try (BufferedReader br = new BufferedReader(new FileReader("beneficiari.txt"))) {
            String linie;
            while ((linie = br.readLine()) != null) {
                String[] c = linie.split("\\|");
                if (c.length >= 5) {
                    Cerere cerere = new Cerere(
                        Integer.parseInt(c[0]), c[1], TipCerere.Neevaluat, c[2], TipCaz.valueOf(c[3])
                    );
                    cerere.setIbanBeneficiar(c[4]);
                    
                    if (ev.evaluareCerere(cerere) == TipCerere.Aprobata) {
                        aprobate.add(cerere);
                    } else {
                        respinse.add(cerere);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Eroare la citirea beneficiarilor: " + e.getMessage());
        }
    }


    public static Cerere introducereManualaCerere(Scanner sc) {
        System.out.println("\n--- Creare Cerere Noua ---");
        System.out.print("Suma dorita: ");
        int suma = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Nume Beneficiar: ");
        String nume = sc.nextLine();

        System.out.print("Descriere: ");
        String desc = sc.nextLine();

        System.out.print("Introduceti IBAN Beneficiar: ");
        String iban = sc.nextLine();

        System.out.println("Tip cauza: 1-Cultural, 2-Social, 3-Infrastructural");
        int opt = sc.nextInt();
        TipCaz tc = (opt == 1) ? TipCaz.Cultural : (opt == 3) ? TipCaz.Infrastructural : TipCaz.Social;

        Cerere noua = new Cerere(suma, nume, TipCerere.Neevaluat, desc, tc);
        noua.setIbanBeneficiar(iban); 
        return noua;
    }

    public void afisare() {
        System.out.println("--------------------------------------------");
        System.out.println("ID: " + IDCerere + " | Beneficiar: " + numeBeneficiar);
        System.out.println("IBAN: " + ibanBeneficiar + " | Status: " + tipCerere.getDesc());
        System.out.println("Goal: " + sumaStransa + " / " + suma + " RON | Publicata: " + (estePublicata ? "DA" : "NU"));
    }

    public void setIbanBeneficiar(String iban) { this.ibanBeneficiar = iban; }
    public void adunaDonatie(int valoare) { 
    	if(valoare>0)
    	this.sumaStransa += valoare;
    	else  throw new IllegalArgumentException("Suma trebuie sa fie pozitiva!");
    }
    public void setTipCerere(TipCerere tip) { this.tipCerere = tip; }
    public void setPublicata(boolean status) { this.estePublicata = status; }
    public boolean isPublicata() { return estePublicata; }

    public TipCerere getTipCerere() {return tipCerere;}
    public Integer getSuma() { return suma; }
    public Integer getSumaStransa(){return sumaStransa;}
    public TipCaz getCaz() { return tipCaz; }
    public Integer getIDCerere() { return IDCerere; }
    public String getNumeBeneficiar() { return numeBeneficiar; }
}