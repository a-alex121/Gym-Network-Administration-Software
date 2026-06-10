import java.time.LocalDateTime;

public class TranzactieAbonament {
    private final String idTranzactie;
    private final Abonament abonament;
    private final Plata plata;
    private final MetodaVanzare metodaVanzare;
    private final Receptioner operator; //
    private final LocalDateTime dataTranzactiei;

    public TranzactieAbonament(Abonament abonament, Plata plata, MetodaVanzare metodaVanzare, Receptioner operator) {
        this.idTranzactie = java.util.UUID.randomUUID().toString();
        this.abonament = abonament;
        this.plata = plata;
        this.metodaVanzare = metodaVanzare;
        this.operator = operator;
        this.dataTranzactiei = LocalDateTime.now();
    }

    public String genereazaRezumat() {
        String numeOp = (operator != null) ? operator.getNume() : "Sistem Automat";
        return String.format("[%s] Vanzare %s | Suma: %.2f RON | Canal: %s | Autor: %s",
                dataTranzactiei.toLocalDate(), idTranzactie.substring(0,8), plata.getSuma(), metodaVanzare, numeOp);
    }
    public Abonament getAbonament() { return abonament; }
    public Plata getPlata() { return plata; }
    public MetodaVanzare getCanal() { return metodaVanzare; }
}
