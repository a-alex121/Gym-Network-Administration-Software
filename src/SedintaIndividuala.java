import java.time.LocalDateTime;

public class SedintaIndividuala extends Sedinta {
    private Client client;

    public SedintaIndividuala(Antrenor antrenor, LocalDateTime data_ora) {
        super(antrenor, data_ora);
        this.client = null;
    }

    @Override
    public int getDisponibilitate() {
        return (client == null) ? 1 : 0;
    }

    @Override
    public void rezervaLoc(Client c) {
        if (this.client == null) {
            this.client = c;
            System.out.println("loc rezervat pentru PT cu " + antrenor.getNume());
        } else {
            System.out.println("e luat locu boss");         }
    }

    @Override
    public void anuleazaRezervare(Client c) {
        if (this.client != null && this.client.equals(c)) {
            this.client = null;
            System.out.println("Rezervare PT anulata.");
        }
    }
}