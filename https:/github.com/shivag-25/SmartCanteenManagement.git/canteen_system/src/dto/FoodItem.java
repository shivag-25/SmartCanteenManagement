package dto;

public class FoodItem {
    private int id;
    private String name;
    private double price;
    private boolean available;

    public FoodItem() {}

    public FoodItem(String name, double price, boolean available) {
        this.name = name;
        this.price = price;
        this.available = available;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return id + "\t" + name + "\t$" + price + "\t" + (available ? "Yes" : "No");
    }
}
