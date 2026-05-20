package modele;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AplicatieMain {
    public static void main(String[] args) {
        List<Donator> donatoriValizi = new ArrayList<>();
        List<Donator> donatoriInvalizi = new ArrayList<>();
        List<Evaluator> evaluatori = new ArrayList<>();
        List<Cerere> cereriAprobate = new ArrayList<>();
        List<Cerere> cereriRespinse = new ArrayList<>();
        
        // Cream un organizator conform diagramelor
        Organizator organizatorAdmin = new Organizator("parola123", "Sef_Platforma");

        Donator.incarcaDate(donatoriValizi, donatoriInvalizi);
        Evaluator.incarcaEvaluatori(evaluatori);
        if (!evaluatori.isEmpty()) {
            Cerere.proceseazaCereri(cereriAprobate, cereriRespinse, evaluatori.get(0));
        }

        Scanner sc = new Scanner(System.in);
        int optiune = -1;

        while (optiune != 0) {
            System.out.println("\n============================================");
            System.out.println("   PLATFORMA DONATII PENTRU CAUZE LOCALE");
            System.out.println("============================================");
            System.out.println("1. Afisare Donatori (Valizi/Invalizi)");
            System.out.println("2. Afisare Evaluatori");
            System.out.println("3. Afisare Beneficiari (Cereri Aprobate)");
            System.out.println("4. Filtrare: Cereri peste o anumita suma");
            System.out.println("5. Filtrare: Cereri dupa tip (Cultural/Social/etc)");
            System.out.println("6. Introducere cerere noua (Validare aleatorie)");
            System.out.println("7. Stergere cerere de pe platforma (dupa ID)");
            System.out.println("8. [Organizator] Publicare caz aprobat (Setare IBAN)");
            System.out.println("9. [Donator] Realizare Transfer Donatie (Creare Chitanta)");
            System.out.println("0. Iesire");
            System.out.print("\nAlegeti optiunea: ");
            
            optiune = sc.nextInt();

            switch (optiune) {
            	
                case 1:
                    System.out.println("\n--- DONATORI VALIZI ---");
                    donatoriValizi.forEach(Donator::afisare);
                    System.out.println("\n--- DONATORI INVALIZI ---");
                    donatoriInvalizi.forEach(Donator::afisare);
                    break;
                case 2:
                    System.out.println("\n--- EVALUATORI ---");
                    evaluatori.forEach(Evaluator::afisare);
                    break;
                case 3:
                    System.out.println("\n--- BENEFICIARI (CERERI APROBATE) ---");
                    cereriAprobate.forEach(Cerere::afisare);
                    break;
                case 4:
                    System.out.print("Introduceti suma minima: ");
                    int pragSuma = sc.nextInt();
                    cereriAprobate.stream().filter(c -> c.getSuma() > pragSuma).forEach(Cerere::afisare);
                    break;
                case 5:
                    System.out.println("Alegeti tipul: 1-Cultural, 2-Social, 3-Infrastructural");
                    int t = sc.nextInt();
                    TipCaz cautat = (t == 1) ? TipCaz.Cultural : (t == 2) ? TipCaz.Social : TipCaz.Infrastructural;
                    cereriAprobate.stream().filter(c -> c.getCaz() == cautat).forEach(Cerere::afisare);
                    break;
                case 6:
                    Cerere nouaCerere = Cerere.introducereManualaCerere(sc);
                    if (!evaluatori.isEmpty()) {
                        boolean procesat = false;
                        while (!procesat) {
                            TipCerere rezultat = evaluatori.get(0).evaluareAleatorie(nouaCerere);
                            if (rezultat == TipCerere.Aprobata) {
                                cereriAprobate.add(nouaCerere);
                                System.out.println(">>> REZULTAT: Cererea a fost APROBATA!");
                                procesat = true;
                            } else {
                                System.out.println(">>> REZULTAT: Cererea a fost RESPINSA.");
                                System.out.print("Doriti sa o mai trimiteti o data la corectat? (d/n): ");
                                String raspuns = sc.next();
                                if (raspuns.equalsIgnoreCase("n")) {
                                    cereriRespinse.add(nouaCerere);
                                    procesat = true;
                                } else {
                                    System.out.println("Se re-trimite cererea spre evaluare...");
                                }
                            }
                        }
                    } else System.out.println("Eroare: Nu exista evaluatori disponibili.");
                    break;
                case 7:
                    System.out.print("Introduceti ID-ul cererii pentru stergere: ");
                    int idSters = sc.nextInt();
                    boolean stearsa = cereriAprobate.removeIf(c -> c.getIDCerere() == idSters) || 
                                      cereriRespinse.removeIf(c -> c.getIDCerere() == idSters);
                    if (stearsa) System.out.println("Succes: Cererea a fost stearsa.");
                    else System.out.println("Eroare: Nu s-a gasit nicio cerere cu ID-ul " + idSters);
                    break;
                    
                case 8: // Organizatorul publica cazul
                    System.out.print("Introduceti ID-ul cererii aprobate pentru publicare: ");
                    int idPub = sc.nextInt();
                    boolean gasitPub = false;
                    for (Cerere c : cereriAprobate) {
                        if (c.getIDCerere() == idPub) {
                            organizatorAdmin.publicaCaz(c, sc);
                            gasitPub = true;
                            break;
                        }
                    }
                    if (!gasitPub) System.out.println("Eroare: Cererea nu a fost gasita printre cele aprobate.");
                    break;
                    
                case 9: // Transfer Donatie
                    if (donatoriValizi.isEmpty()) {
                        System.out.println("Eroare: Nu exista donatori inregistrati pe platforma.");
                        break;
                    }

                   
                    System.out.println("\n--- Selectati Donatorul care face plata ---");
                    for (int i = 0; i < donatoriValizi.size(); i++) {
                        System.out.print((i + 1) + ". ");
                        donatoriValizi.get(i).afisare();
                    }
                    System.out.print("Alegeti numarul donatorului: ");
                    int indexDonator = sc.nextInt() - 1; 

                    
                    if (indexDonator < 0 || indexDonator >= donatoriValizi.size()) {
                        System.out.println("Eroare: Selectie invalida.");
                        break;
                    }

                    Donator donatorSelectat = donatoriValizi.get(indexDonator);

                    // 
                    System.out.print("Introduceti ID-ul cererii PUBLICATE pe care doriti sa o sustineti: ");
                    int idDon = sc.nextInt();
                    boolean gasitDon = false;
                    
                    for (Cerere c : cereriAprobate) {
                        if (c.getIDCerere() == idDon && c.isPublicata()) {
                            System.out.print("Suma pe care doriti sa o donati: ");
                            int sumaDonata = sc.nextInt();
                            
                            // donator ales manual
                            donatorSelectat.doneaza(c, sumaDonata);
                            
                            gasitDon = true;
                            break;
                        }
                    }
                    if (!gasitDon) System.out.println("Eroare: Cererea nu a fost gasita sau nu este publicata.");
                    break;
                case 0:
                    System.out.println("Aplicatia se inchide...");
                    break;
                default:
                    System.out.println("Optiune invalida! Incercati din nou.");
            }
        }
        sc.close();
    }
}