package labs.pm.app;

import labs.pm.data.Product;
import labs.pm.data.ProductManager;
import labs.pm.data.Rating;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.Locale;

public class Shop2 {
    public static void main(String[] args) {
        ProductManager pm = new ProductManager(Locale.getDefault());

        pm.createProduct(101, "Tea", BigDecimal.valueOf(1.99),
                Rating.NOT_RATED);

        pm.reviewProduct(101, Rating.TWO_STAR, "Nice hot cup of tea!");
        pm.reviewProduct(101, Rating.TWO_STAR, "Rather weak tea");
        pm.reviewProduct(101, Rating.TWO_STAR, "Fine tea");
        pm.reviewProduct(101, Rating.TWO_STAR, "Good tea");
        pm.reviewProduct(101, Rating.FIVE_STAR, "Perfect tea");
        pm.reviewProduct(101, Rating.TWO_STAR, "Just add some lemon");

        pm.createProduct(102, "Coffee", BigDecimal.valueOf(1.99),
                Rating.NOT_RATED);
        pm.reviewProduct(102, Rating.THREE_STAR, "Coffee was ok");
        pm.reviewProduct(102, Rating.ONE_STAR, "Where is the milk?!");
        pm.reviewProduct(102, Rating.FIVE_STAR,
                "It's perfect with ten spoons of sugar!");

        pm.createProduct(103, "Cake", BigDecimal.valueOf(3.99),
                Rating.NOT_RATED, LocalDate.now().plusDays(2));
        pm.reviewProduct(103, Rating.FIVE_STAR, "Very nice cake");
        pm.reviewProduct(103, Rating.FOUR_STAR,
                "Good, but I've expected more chocolate");
        pm.reviewProduct(103, Rating.FIVE_STAR, "This cake is perfect!");
//        pm.printProductReport(103);
        pm.createProduct(104, "Cookie", BigDecimal.valueOf(2.99),
                Rating.NOT_RATED, LocalDate.now());
        pm.reviewProduct(104, Rating.THREE_STAR, "Just another cookie");
        pm.reviewProduct(104, Rating.THREE_STAR, "Ok");

        pm.createProduct(105, "Hot Chocolate", BigDecimal.valueOf(2.50),
                Rating.NOT_RATED);
        pm.reviewProduct(105, Rating.FOUR_STAR, "Tasty!");
        pm.reviewProduct(105, Rating.FOUR_STAR, "No bad at all");

        pm.createProduct(106, "Chocolate", BigDecimal.valueOf(2.50),
                Rating.NOT_RATED, LocalDate.now().plusDays(3));
        pm.reviewProduct(106, Rating.TWO_STAR, "Too sweet");
        pm.reviewProduct(106, Rating.THREE_STAR, "Better than cookie");
        pm.reviewProduct(106, Rating.TWO_STAR, "Too bitter");
        pm.reviewProduct(42, Rating.ONE_STAR, "I don't get it!");



        pm.printProductReport(42);


        System.out.println("------------ii------------");

//        pm.printProducts(
//                p -> p.getPrice().floatValue() < 2,
//                (p1, p2) -> p2.getRating().ordinal() - p1.getRating().ordinal()
//        );
//
//        System.out.println("------------------------");
//        pm.printProducts(
//                p -> p.getPrice().floatValue() > 1,
//                (p1, p2) -> p2.getPrice().compareTo(p1.getPrice())
//        );


        /*
        Comparator<Product> comp1 = (p1, p2) -> p2.getRating().ordinal() - p1.getRating().ordinal(); //rating sorter
        Comparator<Product> comp2 = (p1, p2) -> p2.getPrice().compareTo(p1.getPrice());     // price sorter
//        pm.printProducts(comp1.thenComparing(comp2));


        System.out.println("-------------------\n");
//        pm.printProducts(comp2.reversed().thenComparing(comp1));

        */

        // invoking the getDiscount method

        pm.getDiscounts().forEach(
                (rating, discount) -> System.out.println(rating + "\t" + discount)
        );


    }
}
