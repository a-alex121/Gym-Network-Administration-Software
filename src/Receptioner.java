import java.time.LocalDate;
import java.util.List;

public class Receptioner extends Angajat {
    private Boolean inProbe;
    private List<String> limbiVorbite;

    public Receptioner(String nume, String prenume, String cnp, String telefon, String email, float salariu, String iban, TipContract tipContract, Locatie locatieContract, Boolean inProbe, List<String> limbiVorbite) {
        super(nume, prenume, cnp, telefon, email, salariu, iban, tipContract, locatieContract);
        this.inProbe = inProbe;
        this.limbiVorbite = limbiVorbite;
    }

    public Boolean getInProbe() {
        return inProbe;
    }

    public void setInProbe(Boolean inProbe) {
        this.inProbe = inProbe;
    }

    public List<String> getLimbiVorbite() {
        return limbiVorbite;
    }

    public void setLimbiVorbite(List<String> limbiVorbite) {
        this.limbiVorbite = limbiVorbite;
    }
}
