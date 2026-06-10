import java.util.List;
import java.util.ArrayList;

public class TranzactiiAbonamenteService {

    private List<TranzactieAbonament> istoricTranzactii = new ArrayList<>();

    public TranzactieAbonament vindeLaReceptie(Client client, TipAbonament tip, PerioadaAbonament per, String metodaPlata, Receptioner operator) {
        if (operator == null) {
            throw new IllegalArgumentException("Eroare: Lipsa operator pentru vanzarea la receptie!");
        }
        if (!operator.getEsteActiv()) {
            throw new SecurityException("Eroare: Angajatul " + operator.getNume() + " este inactiv");
        }

        return proceseaza(client, tip, per, metodaPlata, MetodaVanzare.RECEPTIE, operator);
    }

    public TranzactieAbonament vindeDigital(Client client, TipAbonament tip, PerioadaAbonament per, String metodaPlata, MetodaVanzare metoda) {
        if (metoda == MetodaVanzare.RECEPTIE) {
            throw new IllegalArgumentException("Eroare.");
        }

        return proceseaza(client, tip, per, metodaPlata, metoda, null);
    }

    private TranzactieAbonament proceseaza(Client client, TipAbonament tip, PerioadaAbonament per, String metodaPlata, MetodaVanzare metoda, Receptioner operator) {

        Abonament abonamentNou = AbonamentFactory.creeazaAbonament(tip, per, false);

        Plata plata = new Plata(abonamentNou.getPretFinal(), metodaPlata);

        TranzactieAbonament tranzactie = new TranzactieAbonament(abonamentNou, plata, metoda, operator);

        client.setAbonament(abonamentNou);

        istoricTranzactii.add(tranzactie);

        return tranzactie;
    }

    public List<TranzactieAbonament> getToateTranzactiile() {
        return new ArrayList<>(istoricTranzactii);
    }
}