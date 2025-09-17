package labs.pm.data;

import java.math.BigDecimal;
import java.text.MessageFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Arrays;
import java.util.*;
import java.util.ResourceBundle;
import java.util.Locale;


public class ProductManager {

    private HashMap<Product, List<Review>> products = new HashMap<>();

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

        Product product = new Food(id, name, price, rating, bestBefore);
        products.putIfAbsent(product, new ArrayList<>());
        //putIfAbsent is based on the logic of the method equals of the class Product
        return product;

    }
    public Product createProduct(int id, String name, BigDecimal price, Rating rating) {

        Product product = new Drink(id, name, price, rating);
        products.putIfAbsent(product, new ArrayList<>());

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
    //practice 9
    /*
    * check the previous branch practice 8 if you want to see what we come with
    *
    *   - We have to use a map of products and a list of reviews
    *
    * */
    public Product reviewProduct(Product product, Rating rating, String comment) {

        List<Review> reviews = products.get(product);
        /*
        * Now we want to calculate the total of stars and count the number of ratings
        * to determine the average rating
        *
        * */
        products.remove( product);
        reviews.add(new Review(rating, comment));
        //sorting capability
        Collections.sort(reviews);


        //now calculate the sum of reviews
        int sum=0;
        for (Review r: reviews){
            sum += r.rating().ordinal();
        }
        product = product.applyRating(Rateable.convert(Math.round((float) sum / reviews.size())));
        products.put(product, reviews);
        return product;

    }

    /*
    * modify it to iterate over the list of reviews
    * */
    public void printProductReport(Product product) {
        //locate the reviews
        List<Review> review = products.get(product);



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
//            txt.append(review.toString());
                //use the resource bundle schema
            txt.append(MessageFormat.format(resources.getString("review"),
                    r.rating().getStars(),
                               r.comments()));
            txt.append("\n");


        }
        //if (review[0] == null){
        if (review.isEmpty()){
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


    //findProduct

    public Product findProduct(int id){
        Product result = null;
        for (Product p: products.keySet()){
            if (p.getId() == id ){
                result = p;
                break;
            }
        }

        return result;
    }

    public Product reviewProduct(int id, Rating rating, String comment) {
        return reviewProduct(findProduct(id), rating, comment);
    }

    public void printProductReport(int id) {
        printProductReport(findProduct(id));

    }



}
