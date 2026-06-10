import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SedintaGrup extends Sedinta {
    private String numeClasa;
    private int numarLocuri;
    private List<Client> participanti;

    public SedintaGrup(Integer id, String numeClasa, int numarLocuri, LocalDateTime data_ora, Antrenor antrenor) {
        super(antrenor, data_ora);         this.numeClasa = numeClasa;
        this.numarLocuri = numarLocuri;
        this.participanti = new ArrayList<Client>();
    }

    @Override
    public int getDisponibilitate() {
        return numarLocuri - participanti.size();
    }

    @Override
    public void rezervaLoc(Client c) {
        if (getDisponibilitate() > 0 && !participanti.contains(c)) {
            participanti.add(c);
            System.out.println("loc rezervat in clasa: " + numeClasa);
        } else {
            System.out.println("activitate indisponibila (clasa plina sau client deja inscris)");
        }
    }

    @Override
    public void anuleazaRezervare(Client c) {
        participanti.remove(c);
    }

    @Override
    public int compareTo(Sedinta altaSedinta) {
        return super.compareTo(altaSedinta);
    }

    public String getNumeClasa() { return numeClasa; }
    public void setNumeClasa(String numeClasa) { this.numeClasa = numeClasa; }
    public int getNumarLocuri() { return numarLocuri; }
    public void setNumarLocuri(int numarLocuri) { this.numarLocuri = numarLocuri; }
}