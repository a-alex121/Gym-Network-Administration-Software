import java.time.LocalDate;

public class Manager extends Angajat {
    private float bugetAlocat;
    private float bonusPerformanta;

    public Manager(String nume, String prenume, String cnp, String telefon, String email, float salariu, String iban, TipContract tipContract, Locatie locatieContract, float bugetAlocat, float bonusPerformanta) {
        super(nume, prenume, cnp, telefon, email, salariu, iban, tipContract, locatieContract);
        this.bugetAlocat = bugetAlocat;
        this.bonusPerformanta = bonusPerformanta;
    }

    public float getBugetAlocat() {

        return bugetAlocat;
    }

    public void setBugetAlocat(float bugetAlocat) {
        this.bugetAlocat = bugetAlocat;
    }

    public float getBonusPerformanta() {
        return bonusPerformanta;
    }

    public void setBonusPerformanta(float bonusPerformanta) {
        this.bonusPerformanta = bonusPerformanta;
    }
}
