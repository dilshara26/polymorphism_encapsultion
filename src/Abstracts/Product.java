package Abstracts;

// Abstract base for all products
public abstract class Product {
    // ENCAPSULATION HOOK: later make these private + add getters/setters
    private String id;
    private String name;
    private double basePrice;

    protected Product(String id, String name, double basePrice) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    // Abstract methods
    public abstract double finalPrice();   // POLYMORPHISM HOOK
    public abstract String kind();



    public String getId() {
        //when retuning trim and show only last 4 digits
        String newId = id.substring(2);
        return newId;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    @Override
    public String toString() {
        return kind() + " - " + name + " (" + id + ")" + "Final price: ";
    }
}
