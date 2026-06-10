import java.time.LocalDateTime;

public class AbonamentFactory {

    public static Abonament creeazaAbonament(TipAbonament tip, PerioadaAbonament perioada, Boolean daytime) {

        if (!tip.esteRecurent()) {
            return new Abonament(
                    tip,
                    PerioadaAbonament.O_SEDINTA,
                    LocalDateTime.now().plusHours(24),
                    tip.getPretBaza(),
                    1, null, null,
                    Boolean.FALSE
            );
        }

        Integer luni = perioada.getNumarLuni();

        Integer intrariFitness = -1;
        Integer sedinteGrup = null;
        Integer sedintePT = null;

        switch (tip) {
            case BASIC:
                break;
            case PREMIUM:
                sedinteGrup = 8 * luni;
                break;
            case VIP:
                sedinteGrup = -1;
                sedintePT = 4 * luni;
                break;
            default:
                throw new IllegalArgumentException("Tip de abonament invalid!");
        }

        Double discountTotal = 0.0;
        if (luni.equals(12)) discountTotal += 0.20;
        else if (luni.equals(6)) discountTotal += 0.10;
        else if (luni.equals(3)) discountTotal += 0.05;

        if (Boolean.TRUE.equals(daytime)) {
            discountTotal += 0.20;
        }

        Double pretFinal = (tip.getPretBaza() * luni) * (1.0 - discountTotal);

        return new Abonament(
                tip, perioada,
                LocalDateTime.now().plusMonths(luni),
                pretFinal,
                intrariFitness, sedinteGrup, sedintePT,
                daytime // Doar aplicăm "ștampila"
        );
    }
}