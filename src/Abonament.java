import java.time.LocalDateTime;

public class Abonament {
    private TipAbonament tip;
    private PerioadaAbonament perioada;
    private LocalDateTime dataExpirare;
    private Boolean esteRecurent;
    private Double pretFinal;

    private Integer intrariFitness;
    private Integer sedinteGrup;
    private Integer sedinteIndividuale;

    private Boolean esteDaytime;

    public Abonament(TipAbonament tip, PerioadaAbonament perioada, LocalDateTime dataExpirare,
                     Double pretFinal, Integer intrariFitness, Integer sedinteGrup,
                     Integer sedinteIndividuale, Boolean esteDaytime) {
        this.tip = tip;
        this.perioada = perioada;
        this.dataExpirare = dataExpirare;
        this.pretFinal = pretFinal;
        this.intrariFitness = intrariFitness;
        this.sedinteGrup = sedinteGrup;
        this.sedinteIndividuale = sedinteIndividuale;
        this.esteDaytime = esteDaytime;
    }

    public TipAbonament getTip() { return tip; }
    public PerioadaAbonament getPerioada() { return perioada; }
    public LocalDateTime getDataExpirare() { return dataExpirare; }
    public Double getPretFinal() { return pretFinal; }

    public Boolean getEsteRecurent() {
        return esteRecurent;
    }

    public void setEsteRecurent(Boolean esteRecurent) {
        this.esteRecurent = esteRecurent;
    }

    public Integer getIntrariFitness() { return intrariFitness; }
    public void setIntrariFitness(Integer intrariFitness) { this.intrariFitness = intrariFitness; }

    public Integer getSedinteGrup() { return sedinteGrup; }
    public void setSedinteGrup(Integer sedinteGrup) { this.sedinteGrup = sedinteGrup; }

    public Integer getSedinteIndividuale() { return sedinteIndividuale; }
    public void setSedinteIndividuale(Integer sedinteIndividuale) { this.sedinteIndividuale = sedinteIndividuale; }

    public Boolean getEsteDaytime() { return esteDaytime; }
}