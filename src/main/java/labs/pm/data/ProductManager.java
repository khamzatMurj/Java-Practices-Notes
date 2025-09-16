package labs.pm.data;

import java.math.BigDecimal;
import java.text.MessageFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Arrays;
import java.util.ResourceBundle;
import java.util.Locale;


public class ProductManager {

    private Product product;
    private Review[] review = new Review[5];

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


    /**
     * the Purpose  :is to add a review to a product
     *
     * Modify the method logic to handle more reviews with the hand of arrays
     *
     * PM 1--->1 Product
     * PM 1--->*Reviews 1---->1 Product
     * PM [List] --->[Objet memebre] Review ---->[Objet membre] Product
     *
     * Review is a record of (rating and comments)
     *
     * @param product
     * @param rating
     * @param comment
     * @return
     */
    public Product reviewProduct(Product product, Rating rating, String comment) {
        //review = new Review(rating, comment);

        /*verify if the review is not null
        *
        * varify the array if it's full
        * */

        if (review[review.length -1] != null){
            review = Arrays.copyOf(review, review.length + 5);
            System.out.println("Good");
        }
        /*
        * Now we want to calculate the total of stars and count the number of ratings
        * to determine the average rating
        *
        * */
        // find first empty slot (including last index) and resize only if truly full
        int i = 0;
        while (i < review.length && review[i] != null) {
            i++;
        }

        // the reviews are full ==> lenghten the size
        if (i == review.length) {
            review = Arrays.copyOf(review, review.length + 5);
            System.out.println("Good");
        }
        review[i] = new Review(rating, comment);

        // recalculate the average based on all non-null reviews
        int sum = 0;
        int count = 0;
        for (Review r : review) {
            if (r == null) break;
            sum += r.rating().ordinal();
            count++;
        }
        if (count > 0) {
            /*
            * Calucate the rating based on total number of stars and the total number of reviews
            * */

            //this.product = product.applyRating(Rateable.convert(Math.round((float) sum/i)));
            //or
            this.product = product.applyRating(Rateable.convert(Math.round((float) sum / count)));
        }
        return this.product;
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
                resources.getString("drink"):
                resources.getString("food");

        Object[] args = {product.getName(),
                moneyFormat.format(product.getPrice()),
                product.getRating().getStars(),
                dateFormat.format(product.getBestBefore()),
                type};

        txt.append(MessageFormat.format(resources.getString("product"), args));

        txt.append("\n");
        for (Review r: review){
            if (r == null){
                break;
            }
            if (r != null) {
//            txt.append(review.toString());
                //use the resource bundle schema
                txt.append(MessageFormat.format(resources.getString("review"),
                        r.rating().getStars(),
                                   r.comments()));

                txt.append("\n");
            }
        }
        if (review[0] == null){
            txt.append(resources.getString("no.reviews"));
            txt.append("\n");
        }

        /*

        old version of one rating

        txt.append("\n");
        if (review != null) {
            //txt.append(review.toString());
            //use the resource bundle schema
            txt.append(MessageFormat.format(resources.getString("review"),
                    review.rating().getStars(),
                               review.comments()));


        } else {
            //txt.append("No review yet.");
            txt.append(resources.getString("no.reviews"));
        }
        txt.append("\n");

         */
        System.out.println(txt);
    }

}
