package labs.pm.data;

import java.math.BigDecimal;
import java.text.MessageFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ResourceBundle;
import java.util.Locale;

public class ProductManager {

    private Product product;
    private Review review;

    /*
    //        * values in a way that is suitable for end-user consumption. This means that you should use
    //    appropriate localization, resource bundles, as well as number and date formatters. For
    //    more information about text formatting and localization, refer to the lesson titled "Text, Date,
    //    Time and Numeric Objects."
    //    a. Open the ProductManager class editor.
    //    b. Add four more instance variables to the ProductManager class to represent Locale,
    //    ResourceBund1e, DateTimeFormatter, and NumberFormat objects.
    //    These variables should be added right after the declaration of the review
    //    variable.
    *
    *
    * */
    private Locale locale;
    private ResourceBundle resources;
    private DateTimeFormatter dateFormat;
    private NumberFormat moneyFormat;

    /*
    * constructor with Locale parameter
    * */

    public ProductManager(Locale locale) {
        this.locale = locale;
        resources = ResourceBundle.getBundle("labs.pm.data.resources", locale);
        dateFormat = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT)
                .localizedBy(locale);
        moneyFormat = NumberFormat.getCurrencyInstance(locale);
    }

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

//    public void printProductReport() {
//        StringBuilder txt = new StringBuilder();
//        txt.append(product.toString()); // print product info or use txt.append(product) to string will be printed automatically
//        txt.append("\n");
//        if (review != null) {
//            txt.append(review.toString());
//        } else {
//            txt.append("No review yet.");
//        }
//        txt.append("\n");
//        System.out.println(txt);
//
//    }
    public void printProductReport() {
        StringBuilder txt = new StringBuilder();
        String type = (product instanceof Drink) ?
                resources.getString("food"):
                resources.getString("drink");

        Object[] args = {product.getName(),
                moneyFormat.format(product.getPrice()),
                product.getRating().getStars(),
                dateFormat.format(product.getBestBefore()),
                type};

        txt.append(MessageFormat.format(resources.getString("product"), args));
        txt.append(product.toString()); // print product info or use txt.append(product) to string will be printed automatically

        txt.append("\n");
        if (review != null) {
//            txt.append(review.toString());
            txt.append(MessageFormat.format(resources.getString("review"),
                    review.rating().getStars(),
                               review.comments()));

        } else {
            //txt.append("No review yet.");
            txt.append(resources.getString("no.reviews"));
        }
        txt.append("\n");
        System.out.println(txt);
    }

}
