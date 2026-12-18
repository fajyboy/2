public class ATVClub {
    private static int totalOrdersCount = 0;
    private static double totalRevenue = 0;

    public static void registerPayment(ATV atv, double finalPrice) {
        if (finalPrice <= 0) return;
        totalOrdersCount++;
        totalRevenue += finalPrice;
        System.out.printf("%s (%s): %.2f руб.%n",
                atv.getName(), atv.getTariff(), finalPrice);
    }

    public static int getTotalOrdersCount() { return totalOrdersCount; }
    public static double getTotalRevenue() { return totalRevenue; }

    public static void printGlobalStats() {
        System.out.println("Всего заказов: " + totalOrdersCount);
        System.out.printf("Общая выручка: %.2f руб.%n", totalRevenue);
    }

    public static void main(String[] args) {
        ProtectiveGear gear = new ProtectiveGear("Шлем и защита", 300);
        ATV standard = new ATV("Yamaha Grizzly", 3500);
        ATV sport = new ATV("Polaris Sportsman", 3500, "Sport");
        ATV monster = new ATV("Can-Am Outlander", 4000, "Monster-Track");

        registerPayment(standard, standard.calculateFinalPrice());
        registerPayment(sport, sport.calculateFinalPrice(gear));
        registerPayment(monster, monster.calculateFinalPrice(gear, 2));

        gear.setPrice(-100);
        System.out.println("Цена экипировки после проверки: " + gear.getPrice());
        System.out.printf("Проверка часов: %.2f руб.%n", sport.calculateFinalPrice(gear, 0));
        printGlobalStats();
    }
}
