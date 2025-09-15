package labs.pm.data;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ProductManager {

    private Product product;
    private Review review;

    public Product createProduct(int id, String name, BigDecimal price, Rating rating, LocalDate bestBefore) {

        product = new Food(id, name, price, rating, bestBefore);
        return product;

    }
    public Product createProduct(int id, String name, BigDecimal price, Rating rating) {

        product = new Drink(id, name, price, rating);
        return product;

    }

    public Product reviewProduct(Product product, Rating rating, String comment) {
        review = new Review(rating, comment);
        this.product = product.applyRating(rating);
        return product;
    }

    /**
     * add a method that printProductReport to creates, prepares and prints the product report on a product and its review.
     *
     * the method should accept no args
     *  the method should return type void
     */

    public void printProductReport() {
        StringBuilder txt = new StringBuilder();
        txt.append(product.toString()); // print product info or use txt.append(product) to string will be printed automatically
        txt.append("\n");
        if (review != null) {
            txt.append(review.toString());
        } else {
            txt.append("No review yet.");
        }
        txt.append("\n");
        System.out.println(txt);

    }

}
