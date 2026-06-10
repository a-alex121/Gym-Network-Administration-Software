public interface Rezervabil {
    void rezervaLoc(Client c);
    void anuleazaRezervare(Client c);
    int getDisponibilitate();
}
