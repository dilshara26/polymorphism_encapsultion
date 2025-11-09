package Classes;

import Abstracts.Product;
import Interfaces.Discountable;
import Interfaces.Shippable;

public class PhysicalProduct extends Product implements Discountable, Shippable {
    // ENCAPSULATION HOOK: make private later
    double weightKg;

    public PhysicalProduct(String id, String name, double basePrice, double weightKg) {
        super(id, name, basePrice);
        this.weightKg = weightKg;
    }

    //0 parameters
    //no data types
    @Override
    public double finalPrice() {
        // Base price minus discount
        return getBasePrice() - (getBasePrice() * discountRate()) ;
    }

    //FINAL PRICE WITH DISCOUNT GIVEN METHOD
    //parameter 1
    //1st para: int
    public double finalPrice(int discountPercent){
        return getBasePrice() - (getBasePrice() * discountPercent) ;
    }

    //parameter 1
    //1st para: double
    public double finalPrice(double discountPercent){
        return getBasePrice() - (getBasePrice() * discountPercent) ;
    }

    //parameter 2
    //1st para: int  , 2nd para:string
    public double finalPrice(int discountPercent,String reason){
        System.out.println("reason: " + reason);
        return getBasePrice() - (getBasePrice() * discountPercent) ;

    }


    @Override
    public double discountRate() {
        return 0.05; // 5% off for physical goods
    }

    @Override
    public double shippingCost() {
        return 100 + (weightKg * 50); // simple shipping cost
    }

    @Override
    public String kind() {
        return "PHYSICAL";
    }
}
