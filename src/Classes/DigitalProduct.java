package Classes;


import Abstracts.Product;
import Interfaces.Discountable;

public class DigitalProduct extends Product implements Discountable {
    // ENCAPSULATION HOOK: make private later
    protected String downloadLink;
    public String LicensingCode;

    public DigitalProduct(String id, String name, double basePrice, String downloadLink) {
        super(id, name, basePrice);
        this.downloadLink = downloadLink;
        this.LicensingCode = "NO CODE AVAILABLE";
    }

    public DigitalProduct(String id, String name, double basePrice, String downloadLink,String licensingCode) {
        super(id, name, basePrice);
        this.downloadLink = downloadLink;
        this.LicensingCode = licensingCode;
    }

    //CONSTRUCTOR WITH LICENSE CODE

    @Override
    public double finalPrice() {
        double VAT = getBasePrice() *0.18;
        return getBasePrice() - (getBasePrice() * discountRate())+ VAT;
    }

    //FINAL PRICE WITH DISCOUNT GIVEN METHOD

    @Override
    public double discountRate() {
        return 0.10; // 10% discount for digital goods
    }

    @Override
    public String kind() {
        return "DIGITAL";
    }
}
