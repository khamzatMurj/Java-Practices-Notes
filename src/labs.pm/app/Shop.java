package labs.pm.app;

import labs.pm.data.Drink;
import labs.pm.data.Food;
import labs.pm.data.Product;
import labs.pm.data.Rating;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Shop {
    public static void main(String[] args) {
        // Premier produit (exemple déjà existant)
//        Product p1 = new Product(101, "Tea",
//                BigDecimal.valueOf(1.99), Rating.THREE_STAR);

        // Deuxième produit = un Drink
        Product p2 = new Drink(102, "Coffee",
                BigDecimal.valueOf(1.99), Rating.FOUR_STAR);

        // Troisième produit = un Food avec date de péremption dans 2 jours
        Product p3 = new Food(103, "Cake",
                BigDecimal.valueOf(3.99), Rating.FIVE_STAR,
                LocalDate.now().plusDays(2));

        // Affichage des produits

//        System.out.println(p1);


        System.out.println(p2);
        System.out.println(p3);
//        Product p6
        Product p7 = new Drink ( 104 , "Chocolate" , BigDecimal. valueOf (2.99) ,Rating.FIVE_STAR) ;
        Product p8 = new Food (104, "Chocolate" , BigDecimal.valueOf(2.99) ,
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


    }
}
