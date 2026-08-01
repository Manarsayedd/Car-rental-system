public class LuxuryCar extends Car{
   final private int insuranceFee;
    private static final int MIN_RENTAL_DAYS = 3;

    public LuxuryCar(int id, String brand, int model, int year, double pricePerDay, int insuranceFee) {
        super(id, brand, model, year, pricePerDay);
        this.insuranceFee = insuranceFee;
    }

    public int getInsuranceFee() {
        return insuranceFee;
    }

    public byte getMinRentalDays() {
        return MIN_RENTAL_DAYS;
    }
}
