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
        pm.printProductReport();


        // Deuxième produit = un Drink
        Product p2 = pm.createProduct(102, "Tea",
                BigDecimal.valueOf(1.99), Rating.NOT_RATED);
        pm.printProductReport();


        p2 = pm.reviewProduct(p2, Rating.FIVE_STAR, "Great coffee!");
        p2 = pm.reviewProduct(p2, Rating.FOUR_STAR, "Good falvors above Really like it !");
        p2 = pm.reviewProduct(p2, Rating.THREE_STAR, "Fine Tea");
        p2 = pm.reviewProduct(p2, Rating.TWO_STAR, "God but not ALL the goo!");
        p2 = pm.reviewProduct(p2, Rating.ONE_STAR, "Just add some Lemon!");
        p2 = pm.reviewProduct(p2, Rating.ONE_STAR, "Just add some Lemon!");
        p2 = pm.reviewProduct(p2, Rating.ONE_STAR, "Just add some Lemon!");

        pm.printProductReport();
/*
        // Troisième produit = un Food avec date de péremption dans 2 jours
        Product p3 = pm.createProduct(103, "Cake",
                BigDecimal.valueOf(3.99), Rating.FIVE_STAR,
                LocalDate.now().plusDays(2));

        // Affichage des produits

//        System.out.println(p1);


        System.out.println(p2);
        System.out.println(p3);
//        Product p6
        Product p7 = pm.createProduct ( 104 , "Chocolate" , BigDecimal. valueOf (2.99) ,Rating.FIVE_STAR) ;
        Product p8 = pm.createProduct (104, "Chocolate" , BigDecimal.valueOf(2.99) ,
                Rating.FIVE_STAR, LocalDate.now().plusDays(2));

        if(p3 instanceof Food){
            System.out.println(((Food)p3).getBestBefore());
        }
        System.out.println("-------------------");
        System.out.println(p7);
        System.out.println(p8);
        System.out.println(Rating.FOUR_STAR.getStars());

        System.out.println("--------------------");
        System.out.println((p8.getDiscount()));
        System.out.println((p7.getDiscount()));

        if(p8 instanceof Food f){
            System.out.println("--test--");
            System.out.println(((Food)f).getBestBefore());
        }
        System.out.println((p8.getBestBefore()));

*/
    }
}
