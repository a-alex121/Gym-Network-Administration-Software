import java.time.LocalTime;

public class AlocareTura {
    private Receptioner receptioner;
    private LocalTime oraInceput;
    private LocalTime oraSfarsit;

    public AlocareTura(Receptioner receptioner, LocalTime oraInceput, LocalTime oraSfarsit) {
        this.receptioner = receptioner;
        this.oraInceput = oraInceput;
        this.oraSfarsit = oraSfarsit;
    }

    public Receptioner getReceptioner() {
        return receptioner;
    }

    public void setReceptioner(Receptioner receptioner) {
        this.receptioner = receptioner;
    }

    public LocalTime getOraInceput() {
        return oraInceput;
    }

    public void setOraInceput(LocalTime oraInceput) {
        this.oraInceput = oraInceput;
    }

    public LocalTime getOraSfarsit() {
        return oraSfarsit;
    }

    public void setOraSfarsit(LocalTime oraSfarsit) {
        this.oraSfarsit = oraSfarsit;
    }
}
