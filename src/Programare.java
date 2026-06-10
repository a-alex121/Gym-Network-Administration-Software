public class Programare {
    private Integer id;
    private Client client;
    private Sedinta sedinta;

    public Programare(Integer id, Client client, Sedinta sedinta) {
        this.id = id;
        this.client = client;
        this.sedinta = sedinta;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Sedinta getSedinta() {
        return sedinta;
    }

    public void setSedinta(Sedinta sedinta) {
        this.sedinta = sedinta;
    }
}
