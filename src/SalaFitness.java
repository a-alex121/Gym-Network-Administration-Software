import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class SalaFitness {
    private String numeSala;
    private String adresa;
    private List<Angajat> angajati;

    private TreeSet<SedintaGrup> orarSedinteGrup;
    private List<SedintaIndividuala> orarSedinteIndividuale;

    private ProgramReceptioneri programReceptie;

    public SalaFitness(String numeSala, String adresa) {
        this.numeSala = numeSala;
        this.adresa = adresa;

        this.angajati = new ArrayList<>();
        this.orarSedinteGrup = new TreeSet<>();
        this.orarSedinteIndividuale = new ArrayList<>();

        this.programReceptie = new ProgramReceptioneri();
    }

    public TreeSet<SedintaGrup> getOrarSedinteGrup() {
        return orarSedinteGrup;
    }

    public void setOrarSedinteGrup(TreeSet<SedintaGrup> orarSedinteGrup) {
        this.orarSedinteGrup = orarSedinteGrup;
    }

    public List<SedintaIndividuala> getOrarSedinteIndividuale() {
        return orarSedinteIndividuale;
    }

    public void setSOraredinteIndividuale(List<SedintaIndividuala> sedinteIndividuale) {
        this.orarSedinteIndividuale = sedinteIndividuale;
    }

    public String getNumeSala() { return numeSala; }
    public List<Angajat> getAngajati() { return angajati; }
    public ProgramReceptioneri getProgramReceptie() { return programReceptie; }

    @Override
    public String toString() {
        return "Sala: " + numeSala +
                "\nSedinte de grup: " + orarSedinteGrup.size() +
                "\nSedinte individuale (PT): " + orarSedinteIndividuale.size();
    }
}