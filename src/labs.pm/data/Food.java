package labs.pm.data;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Food extends Product {
    private LocalDate bestBefore;

    // Constructeur
    public Food(int id, String name, BigDecimal price,
                Rating rating, LocalDate bestBefore) {
        super(id, name, price, rating);
        this.bestBefore = bestBefore;
    }


    //calculate discount
    @Override
    public BigDecimal getDiscount(){
        return (bestBefore.isEqual(LocalDate.now()) ? super.getDiscount() : BigDecimal.ZERO );

    }
    @Override
    public Product applyRating(Rating newRating){
        return new Food(this.getId(), this.getName(), this.getPrice(), newRating, this.getBestBefore());
//        return null;
    }

    @Override
    public String toString() {
        return "Food{" +
                super.toString() +
                ", bestBefore=" + bestBefore +
                '}';
    }
}