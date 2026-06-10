import java.time.LocalDateTime;

public abstract class Sedinta implements Comparable<Sedinta>, Rezervabil {
    protected Integer id;
    protected static Integer nextId = 1;
    protected LocalDateTime dataOra;
    protected Antrenor antrenor;

    public Sedinta(Antrenor antrenor, LocalDateTime dataOra) {
        this.antrenor = antrenor;
        this.dataOra = dataOra;
        this.id = nextId++;
    }

    @Override
    public int compareTo(Sedinta altaSedinta) {
        return this.dataOra.compareTo(altaSedinta.getDataOra());
    }

    @Override
    public String toString() {
        return "Sedinta{" +
                "id=" + id +
                ", data_ora=" + dataOra +
                ", antrenor=" + antrenor +
                '}';
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public LocalDateTime getDataOra() { return dataOra; }
    public void setDataOra(LocalDateTime dataOra) { this.dataOra = dataOra; }
    public Antrenor getAntrenor() { return antrenor; }
    public void setAntrenor(Antrenor antrenor) { this.antrenor = antrenor; }
}

