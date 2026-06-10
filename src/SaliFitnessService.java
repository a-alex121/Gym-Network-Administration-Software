import java.time.LocalDateTime;
import java.util.*;

public class SaliFitnessService {

    private Map<Locatie, SalaFitness> locatii;
    private final TranzactiiAbonamenteService tranzactiiService;
    private List<Client> clienti;

    public SaliFitnessService() {
        this.locatii = new HashMap<>();
        this.tranzactiiService = new TranzactiiAbonamenteService();
        this.clienti = new ArrayList<>();
    }

    void adaugaLocatie(Locatie locatie, SalaFitness sala) {
        locatii.put(locatie, sala);
        System.out.println("Locatia " +  sala.getNumeSala() + " a fost adaugata" );
    }

    public void adaugaClient(Client clientNou) {
        Objects.requireNonNull(clientNou);

        if (clienti.contains(clientNou)) {
            System.out.println("Clientul " + clientNou.getNume() + " cu CNP-ul " +
                    clientNou.getCnp() + " este deja înregistrat.");
            return;
        }

        clienti.add(clientNou);
        System.out.println("Clientul " + clientNou.getNume() + " a fost adaugat in baza de date");
    }


    public void adaugaAngajat(Locatie locatie, Angajat angajatNou) {
        Objects.requireNonNull(angajatNou);
        SalaFitness sala = locatii.get(locatie);

        if (sala.getAngajati().contains(angajatNou)) {
            System.out.println("Angajatul " + angajatNou.getNume() + " cu CNP-ul " +
                    angajatNou.getCnp() + " este deja inregistrat.");
            return;
        }

        sala.getAngajati().add(angajatNou);
        System.out.println("Clientul " + angajatNou.getNume() + " a fost adaugat in baza de date");
    }




    public void adaugaSedintaGrup(Locatie locatie, SedintaGrup sedinta) {
        Objects.requireNonNull(sedinta);
        Objects.requireNonNull(locatie);

        SalaFitness sala = locatii.get(locatie);

        sala.getOrarSedinteGrup().add(sedinta);
    }

    public void afiseazaOrarSedinteGrup(Locatie locatie) {
        Objects.requireNonNull(locatie);
        SalaFitness sala = locatii.get(locatie);

        for (SedintaGrup sedinta : sala.getOrarSedinteGrup()){
            System.out.println(sedinta.toString());
            System.out.println();
        }
    }


    public void adaugaSedintaIndividuala(Locatie locatie, Antrenor antrenor, LocalDateTime data_ora) {
        Objects.requireNonNull(locatie);
        Objects.requireNonNull(antrenor);

        SalaFitness sala = locatii.get(locatie);
        SedintaIndividuala sedinta_individuala = new SedintaIndividuala(antrenor, data_ora);
        sala.getOrarSedinteIndividuale().add(sedinta_individuala);
    }

    public void afiseazaDisponibilitateAntrenor(Antrenor antrenor) {
        SalaFitness sala = locatii.get(antrenor.getLocatieContract());
        for(SedintaIndividuala sedinta: sala.getOrarSedinteIndividuale()){
            if (sedinta.getAntrenor().equals(antrenor)){
                System.out.println(sedinta.toString());
            }
        }
    }


    public void realizeazaRezervare(Client client, Rezervabil activitate) {
        activitate.rezervaLoc(client);
    }

    public void anuleazaRezervare(Client client, Rezervabil activitate) {
        activitate.anuleazaRezervare(client);

        if (activitate instanceof SedintaIndividuala) {
            System.out.println("mesaj 1");
        } else if (activitate instanceof SedintaGrup) {
            System.out.println("mesaj 2");
        }
    }


    public TranzactieAbonament vindeAbonamentLaReceptie(Client client, TipAbonament tip, PerioadaAbonament per, String metodaPlata, Receptioner operator) {
        return tranzactiiService.vindeLaReceptie(client, tip, per, metodaPlata, operator);
    }

    public TranzactieAbonament vindeAbonamentDigital(Client client, TipAbonament tip, PerioadaAbonament per, String metodaPlata, MetodaVanzare metoda) {
        return tranzactiiService.vindeDigital(client, tip, per, metodaPlata, metoda);
    }

    /*public void afiseazaRaportVanzari() {
        System.out.println("--- RAPORT VANZARI ---");
        for (TranzactieAbonament t : tranzactiiService.getToateTranzactiile()) {
            System.out.println(t.afiseazaChitanta());
        }
    }*/

    public boolean permiteAccesSala(Client client) {
        if (client == null) return false;

        if (client.getAbonament() != null && client.getEsteActiv()) {
            System.out.println("[Acces Permis] Bun venit, " + client.getNume());
            return true;
        }

        System.out.println("[Acces Respins] Clientul nu are un abonament valid sau este inactiv.");
        return false;
    }

    public void asigneazaTuraReceptie(Receptioner receptioner, LocalDateTime inceputTura, LocalDateTime sfarsitTura) { }

    public void afiseazaProgramReceptie() { }

}