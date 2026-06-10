import java.time.LocalDate;

public class Ingrijitor extends Angajat {
    public Ingrijitor(String nume, String prenume, String cnp, String telefon, String email, float salariu, String iban, TipContract tipContract, Locatie locatieContract) {
        super(nume, prenume, cnp, telefon, email, salariu, iban, tipContract, locatieContract);
    }
}
