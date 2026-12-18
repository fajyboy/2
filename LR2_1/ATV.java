public class ATV {
    private static final double STANDARD_COEF = 1.0;
    private static final double SPORT_COEF = 1.5;
    private static final double MONSTER_TRACK_COEF = 2.1;
    private final String name;
    private final double basePrice;
    private final String tariff;
    private ProtectiveGear appliedOption = null;

    public ATV(String name, double basePrice, String tariff) {
        this.name = name;
        this.basePrice = basePrice > 0 ? basePrice : 100.0;
        this.tariff = tariff;
    }

    public ATV(String name, double basePrice) {
        this(name, basePrice, "Standard");
    }

    public double calculateFinalPrice() {
        double coefficient = switch (tariff) {
            case "Standard" -> STANDARD_COEF;
            case "Sport" -> SPORT_COEF;
            case "Monster-Track" -> MONSTER_TRACK_COEF;
            default -> STANDARD_COEF;
        };
        return basePrice * coefficient;
    }

    public double calculateFinalPrice(ProtectiveGear gear) {
        return calculateFinalPrice(gear, 1);
    }

    public double calculateFinalPrice(ProtectiveGear gear, int hours) {
        if (hours < 1) {
            System.out.println("Число часов исправлено на 1");
            hours = 1;
        }
        appliedOption = gear;
        return calculateFinalPrice() + gear.getPrice() * hours;
    }

    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }
    public String getTariff() { return tariff; }
    public ProtectiveGear getAppliedOption() { return appliedOption; }
}
