package labs.pm.app;

import labs.pm.data.ProductManager;
import labs.pm.data.Rating;
import labs.pm.exceptions.ProductManagerException;

import java.math.BigDecimal;
import java.time.format.DateTimeParseException;
import java.util.Locale;

public class Shop3 {
    public static void main(String[] args) throws Exception {
        ProductManager pm = new ProductManager("labs.pm.data.resources_en_GB");

//        pm.createProduct(101, "Tea", BigDecimal.valueOf(1.99), Rating.NOT_RATED);
        //replace it with
        pm.parseProduct("F, 101, Tea, 1.99, 0, 2021-09-21");
        pm.parseReview("101, 4, Nice hot cop of tea!");
        pm.parseReview ("101, 4, Nice hot cup of tea") ;
        pm.parseReview ("101, 2, Rather weak tea") ;
        pm.parseReview ("101, 4, Fine tea") ;
        pm.parseReview ("101, 4, Good tea") ;
        pm.parseReview ("101, 5, Perfect tea") ;
        pm.parseReview ("101, 3, Just add some lemon") ;

        System.out.println("--------");
        pm.printProductReport(101);

        System.out.println("-------------------------");



    }
}
