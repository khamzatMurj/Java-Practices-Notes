package labs.pm.data;

import labs.pm.exceptions.ProductManagerException;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.text.MessageFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.FormatStyle;
import java.util.Arrays;
import java.util.*;
import java.util.ResourceBundle;
import java.util.Locale;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;


public class ProductManager {

    private HashMap<Product, List<Review>> products = new HashMap<>();
    private ResourceFormatter formatter;
    private static Map<String, ResourceFormatter> formatters =
            Map.of("en-GB", new ResourceFormatter(Locale.UK),
                    "en-US", new ResourceFormatter(Locale.US),
                    "fr-CA", new ResourceFormatter(Locale.CANADA),
                    "zh-CN", new ResourceFormatter(Locale.CHINA)
                    );

    /*
    *
    * In the practice 11 we will do 2 things :
    *  - Use exception handling to fix logical errors
    *  - Add text Parsing operations
    *
    * */

    //Logging and Exceptions
    private static final Logger logger = Logger.getLogger(ProductManager.class.getName());
    //Logging rousource formatter bundle
    private ResourceBundle config = ResourceBundle.getBundle("labs.pm.data.config");
    private MessageFormat reviewFormat = new MessageFormat(config.getString("review.data.format"));
    private MessageFormat productFormat = new MessageFormat(config.getString("product.data.format"));


    private Path reportsFolder =
            Path.of(config.getString("reports.folder"));

    private Path dataFolder =
            Path.of(config.getString("data.folder"));

    private Path tempFolder =
            Path.of(config.getString("temp.folder"));

    public static class ResourceFormatter {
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

        private ResourceFormatter(Locale locale) {
            this.locale = locale;
            resources = ResourceBundle.getBundle("labs.pm.data.resources", locale);
            dateFormat = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT)
                    .localizedBy(locale);
            moneyFormat = NumberFormat.getCurrencyInstance(locale);
        }

        private String formatProduct(Product product){
            String type = (product instanceof Food) ? resources.getString("food") : resources.getString("drink");
            Object[] args = {product.getName(),
                    moneyFormat.format(product.getPrice()),
                    product.getRating().getStars(),
                    dateFormat.format(product.getBestBefore()),
                    type};

            return MessageFormat.format(resources.getString("product"), args);

        }

        private String formatReview(Review r){
            return MessageFormat.format(resources.getString("review"),
                    r.rating().getStars(),
                    r.comments());
        }

        private String getText(String key){
            return resources.getString(key);
        }
    }

    /*
    * constructor with Locale parameter
    * */

    public ProductManager(Locale locale) {
//        this.formatter = new ProductManager.new ResourceFormatter(locale);
        this(locale.toLanguageTag());

    }

    public ProductManager(String languageTag) {
        changeLocal(languageTag);
        loadAllData();
    }

    public void changeLocal(String languageTag){
        formatter = formatters.getOrDefault(languageTag, formatters.get("en-GB"));
    }

    public static Set<String> getSupportedKeys() {
        return formatters.keySet();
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
//        int sum=0;
//        for (Review r: reviews){
//            sum += r.rating().ordinal();
//        }
//        product = product.applyRating(Rateable.convert(Math.round((float) sum / reviews.size())));

        //now we want to apply rating with stream directly

        product = product.applyRating(Rateable.convert(
                (int) Math.round( reviews.stream()
                        .mapToInt(r -> r.rating().ordinal())
                        .average()
                        .orElse(0)
                )));



        products.put(product, reviews);
        return product;

    }

    /*
    * modify it to iterate over the list of reviews
    * */
    public void printProductReport(Product product) {
        //locate the reviews
        List<Review> review = products.get(product);
        Collections.sort(review);

//        StringBuilder txt = new StringBuilder();
//
//        txt.append(formatter.formatProduct(product));
//
//        txt.append("\n");
        Path productFile =
                reportsFolder.resolve(
                        MessageFormat.format(
                                config.getString("report.file"),
                                product.getId()
                        )
                );



//        for (Review r: review){
////            txt.append(review.toString());
//                //use the resource bundle schema
//            txt.append(formatter.formatReview( r));
//            txt.append("\n");
//        }
//        //if (review[0] == null){
//        if (review.isEmpty()){
//                txt.append(formatter.getText( "no.reviews"));
//                txt.append("\n");
//        }

        //this is where we use the stream
        try (
                PrintWriter out = new PrintWriter(
                        new OutputStreamWriter(
                                Files.newOutputStream(
                                        productFile,
                                        StandardOpenOption.CREATE
                                ), "UTF-8"
                        )
                )
                ) {

            out.append(formatter.formatProduct(product));

            out.append("\n");

            if (review.isEmpty()){
                out.append(formatter.getText( "no.reviews") + '\n');

            } else  {
                out.append(
                        review.stream()
                                .map(r -> formatter.formatReview(r) + '\n')
                                .collect(Collectors.joining())
                );
                //or

                //        review.stream()
                //               .forEach(r -> txt.append(formatter.formatReview(r) + '\n'));

            }
        } catch (IOException e) {
//            logger.log(Level.SEVERE, "Error writing report", e);
            e.printStackTrace();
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
//        System.out.println(out);
    }


    //findProduct

    public Product findProduct(int id) throws ProductManagerException {
        Product result = null;

//        for (Product p: products.keySet()){
//            if (p.getId() == id ){
//                result = p;
//                break;
//            }
//        }
        //2. Modify logic in the findProduct method of the ProductManager class to use Streams.

        result = products.keySet().stream()
                .filter(p -> p.getId() == id)
                .findFirst()
//                .orElseGet(() -> null); this is the default value
                //.get(); // this method return noSuchElementException
                .orElseThrow(() -> new ProductManagerException("Product with id "+ id + " not found !")); //or this to use your special  exception

        return result;
    }

    public Product reviewProduct(int id, Rating rating, String comment) {
        try {
            return reviewProduct(findProduct(id), rating, comment);
        } catch (ProductManagerException e) {
            logger.log(Level.INFO, e.getMessage());
            return null;
        }
    }

    public void printProductReport(int id) {
        try {
            printProductReport(findProduct(id));
        } catch (ProductManagerException e) {
            logger.log(Level.INFO, e.getMessage());

        }
//        catch (IOException ioe){
//            logger.log(Level.SEVERE,
//                    "Error Printing Product report"+ioe.getMessage(), ioe);
//        }

    }

//    > 1.4 Modify the logic in the **print Products** method Of the ProduetManager Class to use Streams.
    /*
    * Adding a predicate parameter called filter to the printProducts method
    * */
    public void printProducts(Predicate<Product> filter, Comparator<Product> sorter){
//        List<Product> productList = new ArrayList<>(products.keySet());
//        productList.sort(sorter);



        StringBuilder txt = new StringBuilder();
//        for (Product p :productList){
//            txt.append(formatter.formatProduct(p));
//            txt.append("\n");
//        }
//        System.out.println(txt);

        /*

        * This algorithm cannot be correctly parallelized, because it needs to maintain the
            order of text elements that are combined into a single text, and it appends these
            text elements to a mutable StringBuilder object, instead of using the collect
            and Collectors . joining methods to assemble the formatted lines of text
            together and only then append a result to the StringBuilder.
        */
        products.keySet()
                .stream()
                .sorted(sorter)
                //filter here after sort
                .filter(filter)
                .forEach(p -> txt.append(formatter.formatProduct(p) + '\n'));

        System.out.println(txt);
    }

    /*
    *
    * Method parser for the review
    * */
//    public Review parseReview(String txt) throws ProductManagerException {
    private Review parseReview(String txt) {
        Review review = null;

        // review parsing logic
        try {
            Object[] values = reviewFormat.parse(txt);
//            reviewProduct(Integer.parseInt((String)values[0]),
//                    Rateable.convert(Integer.parseInt((String)values[1])),
//                    (String)values[2]
//                    );
            review = new Review(
                    Rateable.convert(Integer.parseInt((String) values[0])),
                    (String) values[1]
            );

        } catch (ParseException | NumberFormatException e) {
            logger.log(Level.WARNING, "Error parsing review "+ txt, e.getMessage());
//            throw new ProductManagerException("Unable to parse review "+ e);

//            throw new ProductManagerException("Unable to parse review "+ e);
        }
        return review;
    }
    /*Method parser for the product */
    private Product parseProduct(String txt) throws Exception {
        Product product = null;
        try {
            Object[] values = productFormat.parse(txt);
            int id = Integer.parseInt((String)values[1]);
            String name = (String)values[2];
            BigDecimal price = BigDecimal.valueOf(Double.parseDouble((String)values[3]));
            Rating rating = Rateable.convert(Integer.parseInt((String)values[4]));

            switch ((String)values[0]) {
                case "D":
                    product = new Drink(id, name, price, rating);
                    break;
                case "F":
                    LocalDate bestBefore = LocalDate.parse((String)values[5]);
                    product = new Food(id, name, price, rating, bestBefore);


            }

        } catch (ParseException | NumberFormatException
                | DateTimeParseException e) {
            logger.log(Level.WARNING, "Error parsing product "+ txt, e.getMessage());

        }

        return product;

    }

    private List<Review> loadReviews(Product product) {
        List<Review> reviews = null;
        Path file =
                dataFolder.resolve(
                        MessageFormat.format(
                                config.getString("reviews.data.file"),
                                product.getId()
                        )
                );

        if (Files.notExists(file)) {
            reviews = new ArrayList<>();
        }
        else {
            try {
                reviews = Files.lines(file, Charset.forName("UTF-8"))
                        .map(text -> {
                                return parseReview(text);
                        })
                        .filter(review -> review != null)
                        .collect(Collectors.toList());
            } catch (IOException e) {
                logger.log(Level.WARNING, "Error loading reviews"+e.getMessage(), e);
            }
        }
        return reviews;

    }

    /*
    * Resolve the LoadProduct
    *
    * */
    private Product loadProduct(Path file) {
        Product product = null;
        try {
            product = parseProduct(
                    Files.lines(dataFolder.resolve(file),
                                    Charset.forName("UTF-8"))
                            .findFirst()
                            .orElseThrow());
        } catch (Exception e) {
//            throw new RuntimeException(e);
            logger.log(Level.WARNING, "Error loading product"+e.getMessage(), e);

        }

        // product loading logic will be added here
        return product;
    }

    private  List<Review> loadReview(Product product) {
        List<Review> reviews = null;

        Path file =
                dataFolder.resolve(
                        MessageFormat.format(
                                config.getString("reviews.data.file"),
                                product.getId()
                        )
                );

        if(Files.notExists(file)){
            reviews = new ArrayList<>();
        }else {
            try {
                reviews = Files.lines(file, Charset.forName("UTF-8"))
                        .map(text -> parseReview(text))
                        .filter(review -> review != null)
                        .collect(Collectors.toList());
            } catch (IOException e) {
//                throw new RuntimeException(e);
                logger.log(Level.WARNING, "Error loading reviews"+e.getMessage(), e);
            }

        }


        return reviews;
    }


    /*
    * New operation method to add all products:
    * */

    private void loadAllData()  {
        try {
            products = (HashMap<Product, List<Review>>) Files.list(dataFolder)
                    .filter(file -> file.getFileName().toString().startsWith("product")) //filter(eliminates) files that starts with product
                    .map(file -> loadProduct(file))
                    .filter(product -> product != null) // eliminates products are null
                    .collect(Collectors.toMap(
                            product -> product,
                            product -> loadReview(product)
                    ));
        } catch (IOException e) {
            logger.log(Level.WARNING, "Error loading data"+e.getMessage(), e);

        }

    }



    /*
    *   Add a new public method called getDiscounts that should return a Map object that
        uses the String star value Of product rating as a key and the calculated discount
        figure formatted as a string as a value. This method should accept no arguments.
    */

    public Map<String, String> getDiscounts() {
        return products.keySet()
                .stream()
                .collect(
                        Collectors.groupingBy(
                                product -> product.getRating().getStars(),
                                Collectors.collectingAndThen(
                                        Collectors.summingDouble(product -> product.getDiscount().doubleValue()),
                                        discount -> formatter.moneyFormat.format(discount)
                                )
                        )
                );
        /*
        *
         Map<String, List<Product>> groups = {
                "★★★☆☆" = [Bread, Butter],
                "★★★★☆" = [Milk, Cheese],
                "★★★★★" = [Chocolate]
                };
        *
        *
             {
               "★★★☆☆" = 1.3,
               "★★★★☆" = 2.7,
               "★★★★★" = 2.0
            }

        *
        * */
    }



}
