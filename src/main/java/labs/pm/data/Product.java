package labs.pm.data;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Objects;

public sealed abstract class Product implements Rateable<Product> permits Food, Drink {
    private int id;
    private String name;
    private BigDecimal price;
    public static final BigDecimal DISCOUNT_RATE=new BigDecimal("0.1");
    private Rating rating;


    // constructor
    Product(int id, String name, BigDecimal price, Rating rating) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.rating = rating;
    }
    Product() {
        this(0,"no name",BigDecimal.ZERO);
    }

    // second constructor
    Product(int id, String name, BigDecimal price) {
        this(id, name, price, Rating.NOT_RATED);
    }

    // Getter pour id
    public int getId() {
        return id;
    }
    // Setter pour id
    public void setId(int id) {
        this.id = id;
    }
    // Getter pour name
    public String getName() {
        return name;
    }
    // Setter pour name
    public void setName(String name) {
        this.name = name;
    }
    // Getter pour price
    public BigDecimal getPrice() {
        return price;
    }
    // Setter pour price
    public void setPrice(BigDecimal price) {
        this.price = price;
    }


    public Rating getRating() {
        return this.rating;
    }


    /**
     * Assumes that the best before date is today
     *
     * @return the current date
     */
    public LocalDate getBestBefore() {
        return LocalDate.now();
    }

    public BigDecimal getDiscount(){
        return this.price.multiply(this.DISCOUNT_RATE).setScale(2, RoundingMode.HALF_UP);
    }

    public abstract Product applyRating(Rating newRating);
//        return new Product(id, name, price, newRating);


    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", rating=" + rating.getStars() +
                ", bestBefore=" + getBestBefore() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id == product.id;
    }

    
}
