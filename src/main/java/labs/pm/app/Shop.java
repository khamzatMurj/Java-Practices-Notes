package labs.pm.app;

import labs.pm.data.Product;
import labs.pm.data.ProductManager;
import labs.pm.data.Rating;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Locale;

public class Shop {
    public static void main(String[] args) {
        // Premier produit (exemple déjà existant)
//        Product p1 = new Product(101, "Tea",
//                BigDecimal.valueOf(1.99), Rating.THREE_STAR);
        System.out.println(
                Shop.class.getResource("/labs/pm/data/resources.properties")
        );
        ProductManager pm = new ProductManager(Locale.getDefault());

        Product p1 = pm.createProduct(102, "Coffe",
                BigDecimal.valueOf(1.99), Rating.NOT_RATED, LocalDate.now().plusDays(3));
        pm.printProductReport(p1);


        // Deuxième produit = un Drink
        Product p2 = pm.createProduct(102, "Tea",
                BigDecimal.valueOf(1.99), Rating.NOT_RATED);
        pm.printProductReport(p2);


        p2 = pm.reviewProduct(p2, Rating.FIVE_STAR, "Great coffee!");
        p2 = pm.reviewProduct(p2, Rating.FOUR_STAR, "Good falvors above Really like it !");
        p2 = pm.reviewProduct(p2, Rating.THREE_STAR, "Fine Tea");
        p2 = pm.reviewProduct(p2, Rating.TWO_STAR, "God but not ALL the goo!");
        p2 = pm.reviewProduct(p2, Rating.ONE_STAR, "Just add some Lemon!");
        p2 = pm.reviewProduct(p2, Rating.ONE_STAR, "Just add some Lemon!");
        p2 = pm.reviewProduct(p2, Rating.ONE_STAR, "Just add some Lemon!");

        pm.printProductReport(p2);
        Product p3 = pm.createProduct(103, "Cake",
                BigDecimal.valueOf(3.99), Rating.NOT_RATED,
                LocalDate.now());
        p3 = pm.reviewProduct(p3, Rating.FIVE_STAR, "Very nice cake");
        p3 = pm.reviewProduct(p3, Rating.FOUR_STAR,
                "Good, but I've expected more chocolate!");
        p3 = pm.reviewProduct(p3, Rating.FIVE_STAR, "This cake is perfect!");
        pm.printProductReport(p3);
        Product p4 = pm.createProduct(104, "Cookie",
                BigDecimal.valueOf(2.99), Rating.NOT_RATED,
                LocalDate.now());
        p4 = pm.reviewProduct(p4, Rating.THREE_STAR, "Just another cookie");
        p4 = pm.reviewProduct(p4, Rating.THREE_STAR, "Ok");
        pm.printProductReport(p4);
        Product p5 = pm.createProduct(105, "Hot Chocolate",
                BigDecimal.valueOf(2.50), Rating.NOT_RATED);
        p5 = pm.reviewProduct(p5, Rating.FOUR_STAR, "Tasty!");
        p5 = pm.reviewProduct(p5, Rating.FOUR_STAR, "No bad at all");
        pm.printProductReport(p5);
        Product p6 = pm.createProduct(106, "Chocolate",
                BigDecimal.valueOf(2.50), Rating.NOT_RATED,
                LocalDate.now().plusDays(3));
        p6 = pm.reviewProduct(p6, Rating.TWO_STAR, "Too sweet");
        p6 = pm.reviewProduct(p6, Rating.THREE_STAR, "Better then cookie");
        p6 = pm.reviewProduct(p6, Rating.TWO_STAR, "Too bitter");
        p6 = pm.reviewProduct(p6, Rating.ONE_STAR, "I don't get it!");
        pm.printProductReport(p6);
    }
}
