import java.util.ArrayList;

public class Client extends Persoana {
    private String dataInscrierii;
    private Abonament abonament;
    private String scop_fitness;
    private Boolean esteActiv;
    private ArrayList<Rezervabil> activitatiProgramate;
    private Integer id;
    private static Integer nextId = 1;

    public Client(String nume, String prenume, String cnp, String telefon, String email, String dataInscrierii, Abonament abonament, String scop_fitness, boolean esteActiv) {
        super(nume, prenume, cnp, telefon, email);
        this.dataInscrierii = dataInscrierii;
        this.abonament = abonament;
        this.scop_fitness = scop_fitness;
        this.esteActiv = esteActiv;
        this.activitatiProgramate = new ArrayList<>();
        this.id = nextId++;
    }

    public void adaugaInAgenda(Rezervabil activitate) {
        this.activitatiProgramate.add(activitate);
    }

    public void stergeDinAgenda(Rezervabil activitate) {
        this.activitatiProgramate.remove(activitate);
    }

    public void afiseazaAgenda() {
        System.out.println("Agenda lui " + this.getNume() + " " + this.getPrenume());

        if (activitatiProgramate.isEmpty()) {
            System.out.println("Nicio activitate programata.");
            return;
        }

        for (Rezervabil activitate : activitatiProgramate) {
            System.out.println(" -> " + activitate.toString());
        }
    }

    public ArrayList<Rezervabil> getActivitatiProgramate() {
        return activitatiProgramate;
    }

    public String getDataInscrierii() {
        return dataInscrierii;
    }

    public void setDataInscrierii(String dataInscrierii) {
        this.dataInscrierii = dataInscrierii;
    }

    public Abonament getAbonament() {
        return abonament;
    }

    public void setAbonament(Abonament abonament) {
        this.abonament = abonament;
    }

    public String getScop_fitness() {
        return scop_fitness;
    }

    public void setScop_fitness(String scop_fitness) {
        this.scop_fitness = scop_fitness;
    }

    public boolean getEsteActiv() {
        return esteActiv;
    }

    public void setEsteActiv(Boolean esteActiv) {
        this.esteActiv = esteActiv;
    }

    public Integer getId() {
        return id;
    }
}
