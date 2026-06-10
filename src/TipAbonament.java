public enum TipAbonament {
    ONE_TIME("Intrare Unica", false, 35.0),
    BASIC("Abonament Basic", true, 150.0),
    PREMIUM("Abonament Premium", true, 250.0),
    VIP("Abonament VIP", true, 500.0);

    private final String numeAfisat;
    private final boolean esteRecurent;
    private final double pretBaza;

    TipAbonament(String numeAfisat, boolean esteRecurent, double pretBaza) {
        this.numeAfisat = numeAfisat;
        this.esteRecurent = esteRecurent;
        this.pretBaza = pretBaza;
    }

    public String getNumeAfisat() { return numeAfisat; }
    public boolean esteRecurent() { return esteRecurent; }
    public double getPretBaza() { return pretBaza; }
}