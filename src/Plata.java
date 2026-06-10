import java.time.LocalDateTime;

public class Plata {
    private Double suma;
    private LocalDateTime dataPlatii;
    private String metodaPlata;

    public Plata(Double suma, String metodaPlata) {
        this.suma = suma;
        this.metodaPlata = metodaPlata;
        this.dataPlatii = LocalDateTime.now();
    }

    public Double getSuma() {
        return suma;
    }

    public void setSuma(Double suma) {
        this.suma = suma;
    }

    public LocalDateTime getDataPlatii() {
        return dataPlatii;
    }

    public void setDataPlatii(LocalDateTime dataPlatii) {
        this.dataPlatii = dataPlatii;
    }

    public String getMetodaPlata() {
        return metodaPlata;
    }

    public void setMetodaPlata(String metodaPlata) {
        this.metodaPlata = metodaPlata;
    }
}
