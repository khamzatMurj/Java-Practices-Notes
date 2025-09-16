package labs.pm.data;

import java.math.BigDecimal;
import java.time.LocalTime;

public non-sealed class Drink extends Product {

    // Constructeur
    Drink(int id, String name, BigDecimal price, Rating rating) {
        super(id, name, price, rating);
    }

    //override the methode discount
    //apply discount bettween 17:30 - 18:30
    //import java.time.LocalTime
    @Override
    public BigDecimal getDiscount() {
        LocalTime now = LocalTime.now();
        return (now.isAfter(LocalTime.of(17,30)) &&
                now.isBefore(LocalTime.of(18,30)))
                ? super.getDiscount() : BigDecimal.ZERO;
    }

    @Override
    public Product applyRating(Rating newRating){
        return new Drink(this.getId(), this.getName(), this.getPrice(), newRating);
    }


}