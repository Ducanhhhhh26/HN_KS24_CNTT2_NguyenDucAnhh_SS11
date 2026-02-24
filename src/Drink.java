public abstract class Drink {
    protected String id;
    protected String name;
    protected double price;

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    /** Tính giá thực tế của đồ uống */
    public abstract double calculatePrice();

    /** In ra Mã, Tên và Giá gốc */
    public void displayInfo() {
        System.out.printf("Mã: %s, Tên: %s, Giá gốc: %.0f%n", id, name, price);
    }
}
