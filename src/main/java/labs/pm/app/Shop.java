package labs.pm.app;

import labs.pm.data.Product;
import labs.pm.data.ProductManager;
import labs.pm.data.Rating;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Locale;

public class Shop {
    public static void main(String[] args) {
        ProductManager pm = new ProductManager(Locale.UK);
        pm.createProduct(101, "Tea", BigDecimal.valueOf(1.99),
                Rating.NOT_RATED);
        pm.printProductReport(101);
        pm.reviewProduct(101, Rating.FOUR_STAR, "Nice hot cup of tea!");
        pm.reviewProduct(101, Rating.TWO_STAR, "Rather weak tea");
        pm.reviewProduct(101, Rating.FOUR_STAR, "Fine tea");
        pm.reviewProduct(101, Rating.FOUR_STAR, "Good tea");
        pm.reviewProduct(101, Rating.FIVE_STAR, "Perfect tea");
        pm.reviewProduct(101, Rating.THREE_STAR, "Just add some lemon");
        pm.printProductReport(42);
//        pm.createProduct(102, "Coffee", BigDecimal.valueOf(1.99),
//                Rating.NOT_RATED);
//        pm.reviewProduct(102, Rating.THREE_STAR, "Coffee was ok");
//        pm.reviewProduct(102, Rating.ONE_STAR, "Where is the milk?!");
//        pm.reviewProduct(102, Rating.FIVE_STAR,
//                "It's perfect with ten spoons of sugar!");
//        pm.printProductReport(102);
//        pm.createProduct(103, "Cake", BigDecimal.valueOf(3.99),
//                Rating.NOT_RATED, LocalDate.now().plusDays(2));
//        pm.reviewProduct(103, Rating.FIVE_STAR, "Very nice cake");
//        pm.reviewProduct(103, Rating.FOUR_STAR,
//                "Good, but I've expected more chocolate");
//        pm.reviewProduct(103, Rating.FIVE_STAR, "This cake is perfect!");
//        pm.printProductReport(103);
//        pm.createProduct(104, "Cookie", BigDecimal.valueOf(2.99),
//                Rating.NOT_RATED, LocalDate.now());
//        pm.reviewProduct(104, Rating.THREE_STAR, "Just another cookie");
//        pm.reviewProduct(104, Rating.THREE_STAR, "Ok");
//        pm.printProductReport(104);
//        pm.createProduct(105, "Hot Chocolate", BigDecimal.valueOf(2.50),
//                Rating.NOT_RATED);
//        pm.reviewProduct(105, Rating.FOUR_STAR, "Tasty!");
//        pm.reviewProduct(105, Rating.FOUR_STAR, "No bad at all");
//        pm.printProductReport(105);
//        pm.createProduct(106, "Chocolate", BigDecimal.valueOf(2.50),
//                Rating.NOT_RATED, LocalDate.now().plusDays(3));
//        pm.reviewProduct(106, Rating.TWO_STAR, "Too sweet");
//        pm.reviewProduct(106, Rating.THREE_STAR, "Better than cookie");
//        pm.reviewProduct(106, Rating.TWO_STAR, "Too bitter");
//        pm.reviewProduct(106, Rating.ONE_STAR, "I don't get it!");
//        pm.printProductReport(106);
//
//
//        Product p2 = pm.createProduct(107, "Coffee",
//                BigDecimal.valueOf(1.99),Rating.NOT_RATED);
//        p2 = pm.reviewProduct(p2, Rating.THREE_STAR, "Coffee was ok");
//        p2 = pm.reviewProduct(p2, Rating.ONE_STAR, "Where is the milk?!");
//        p2 = pm.reviewProduct(p2, Rating.FIVE_STAR,
//                "It's perfect with ten spoons of sugar!");
//        pm.printProductReport(p2);
//        Product p3 = pm.createProduct(103, "Cake",
//                BigDecimal.valueOf(3.99), Rating.NOT_RATED,
//                LocalDate.now());
//        p3 = pm.reviewProduct(p3, Rating.FIVE_STAR, "Very nice cake");
//        p3 = pm.reviewProduct(p3, Rating.FOUR_STAR,
//                "Good, but I've expected more chocolate!");
//        p3 = pm.reviewProduct(p3, Rating.FIVE_STAR, "This cake is perfect!");
//        pm.printProductReport(p3);
//        Product p4 = pm.createProduct(104, "Cookie",
//                BigDecimal.valueOf(2.99), Rating.NOT_RATED,
//                LocalDate.now());
//        p4 = pm.reviewProduct(p4, Rating.THREE_STAR, "Just another cookie");
//        p4 = pm.reviewProduct(p4, Rating.THREE_STAR, "Ok");
//        pm.printProductReport(p4);
//        Product p5 = pm.createProduct(105, "Hot Chocolate",
//                BigDecimal.valueOf(2.50), Rating.NOT_RATED);
//        p5 = pm.reviewProduct(p5, Rating.FOUR_STAR, "Tasty!");
//        p5 = pm.reviewProduct(p5, Rating.FOUR_STAR, "No bad at all");
//        pm.printProductReport(p5);
//        Product p6 = pm.createProduct(106, "Chocolate",
//                BigDecimal.valueOf(2.50), Rating.NOT_RATED,
//                LocalDate.now().plusDays(3));
//        p6 = pm.reviewProduct(p6, Rating.TWO_STAR, "Too sweet");
//        p6 = pm.reviewProduct(p6, Rating.THREE_STAR, "Better then cookie");
//        p6 = pm.reviewProduct(p6, Rating.TWO_STAR, "Too bitter");
//        p6 = pm.reviewProduct(p6, Rating.ONE_STAR, "I don't get it!");
//        pm.printProductReport(p6);
    }
}
