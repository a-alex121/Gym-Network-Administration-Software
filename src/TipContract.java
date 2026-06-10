public enum TipContract {
    FULL_TIME(8),
    PART_TIME(4);

    private final int orePeZi;

    TipContract(int orePeZi) {
        this.orePeZi = orePeZi;
    }

    public int getOrePeZi() {
        return orePeZi;
    }
}
