package labs.pm.data;


/**
 *
 * @param <T> we add generic to enable the capacity of the interface to apply rating to various other types
 */
@FunctionalInterface
public interface Rateable <T>{
    public static final Rating DEFAULT_RATING = Rating.NOT_RATED;


    /**
     * one abstract method, @functionalInterface prevent from define more abstracts ones 
     * @param Rating
     * @return
     */
    public T applyRating(Rating Rating);

    public default Rating getRating(Rating rating){

        return DEFAULT_RATING;
    }

    public static Rating convert(int stars) {
        return (stars < 5 && stars > 0) ? Rating.values()[stars] : DEFAULT_RATING;
    }

    /**
     * overloaded applyRating method
     */
    public default T applyRating(int stars) {
        return applyRating(convert(stars));
    }




}
