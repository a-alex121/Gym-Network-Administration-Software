public enum PerioadaAbonament {
    O_SEDINTA(0),
    O_LUNA(1),
    TREI_LUNI(3),
    SASE_LUNI(6),
    UN_AN(12);

    private final int numarLuni;

    PerioadaAbonament(int numarLuni) {
        this.numarLuni = numarLuni;
    }

    public int getNumarLuni() { return numarLuni; }
}
