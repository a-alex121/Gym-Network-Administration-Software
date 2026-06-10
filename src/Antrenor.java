import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Antrenor extends Angajat {
    private Set<Specializare> specializari;

    public void adaugaSpecializare(Specializare s) {
        this.specializari.add(s);
    }

    public Set<Specializare> getSpecializari() {
        return specializari;
    }

    public Antrenor(String nume, String prenume, String cnp, String telefon, String email, float salariu, LocalDate dataAngajarii, String iban, TipContract tipContract, Locatie locatieContract, Boolean esteActiv, Set<Specializare> specializari) {
        super(nume, prenume, cnp, telefon, email, salariu, iban, tipContract, locatieContract);
        this.specializari = specializari;
    }

    public void setSpecializari(Set<Specializare> specializari) {
        this.specializari = specializari;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Antrenor antrenor = (Antrenor) o;
        return Objects.equals(cnp, antrenor.cnp);
    }

}
