import java.time.LocalDate;
import java.util.Set;

public class Angajat extends Persoana {
    protected float salariu;
    protected LocalDate dataAngajarii;
    protected String iban;
    protected TipContract tipContract;
    protected Locatie locatieContract;
    protected Boolean esteActiv;
    protected static Integer nextId = 0;
    protected Integer id;

    public Angajat(String nume, String prenume, String cnp, String telefon, String email, float salariu, String iban, TipContract tipContract, Locatie locatieContract) {
        super(nume, prenume, cnp, telefon, email);
        this.salariu = salariu;
        this.dataAngajarii = LocalDate.now();
        this.iban = iban;
        this.tipContract = tipContract;
        this.locatieContract = locatieContract;
        this.esteActiv = Boolean.TRUE;
        this.id = nextId++;
    }

    public float getSalariu() {
        return salariu;
    }

    public void setSalariu(float salariu) {
        this.salariu = salariu;
    }

    public LocalDate getDataAngajarii() {
        return dataAngajarii;
    }

    public void setDataAngajarii(LocalDate dataAngajarii) {
        this.dataAngajarii = dataAngajarii;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public TipContract getTipContract() {
        return tipContract;
    }

    public void setTipContract(TipContract tipContract) {
        this.tipContract = tipContract;
    }

    public Locatie getLocatieContract() {
        return locatieContract;
    }

    public void setLocatieContract(Locatie locatieContract) {
        this.locatieContract = locatieContract;
    }

    public Boolean getEsteActiv() {
        return esteActiv;
    }

    public void setEsteActiv(Boolean esteActiv) {
        this.esteActiv = esteActiv;
    }
}
