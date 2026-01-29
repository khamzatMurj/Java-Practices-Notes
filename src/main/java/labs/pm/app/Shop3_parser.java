package labs.pm.app;

import labs.pm.data.ProductManager;

public class Shop3_parser {
    public static void main(String[] args) throws Exception {
        ProductManager pm = new ProductManager("");

//        pm.createProduct(101, "Tea", BigDecimal.valueOf(1.99), Rating.NOT_RATED);
        //replace it with
//        pm.parseProduct("F, 101, Tea, 1.99, 0, 2021-09-21");
//        pm.parseReview("101, 4, Nice hot cop of tea!");
//        pm.parseReview ("101, 4, Nice hot cup of tea") ;
//        pm.parseReview ("101, 2, Rather weak tea") ;
//        pm.parseReview ("101, 4, Fine tea") ;
//        pm.parseReview ("101, 4, Good tea") ;
//        pm.parseReview ("101, 5, Perfect tea") ;
//        pm.parseReview ("101, 3, Just add some lemon") ;
//        pm.parseProduct("F, 101, Tea, 1.99, 0, 2021-09-234");
//        pm.parseProduct("D, 101, da, 1.99, 0");
        /*
        * using pm.parseProduct below directly as the mecanisme of reading files is already private
        *
        * */

        System.out.println("--------");
        pm.printProductReport(101);
        pm.printProductReport(103);

        System.out.println("-------------------------");



    }
}
