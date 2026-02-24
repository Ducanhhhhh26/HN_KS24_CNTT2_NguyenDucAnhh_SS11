public class Main {
    public static void main(String[] args) {
        Drink[] drinks = new Drink[3];
        drinks[0] = new Coffee("CF001", "Bạc sỉu", 30000, true);
        drinks[1] = new FruitJuice("FJ001", "Nước cam", 40000, 10);
        drinks[2] = null;

        for (int i = 0; i < drinks.length; i++) {
            Drink d = drinks[i];
            if (d == null) {
                System.out.printf("drinks[%d] = NULL%n", i);
                continue;
            }
            d.displayInfo();
            System.out.printf("Thành tiền: %.0f%n", d.calculatePrice());
            if (d instanceof IMixable) {
                ((IMixable) d).mix();
            }
            System.out.println("-----------------");
        }
    }
}
