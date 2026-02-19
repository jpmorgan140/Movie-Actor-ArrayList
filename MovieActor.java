package csci2011.morganlab9;

/**
 *CSCI 2011 Lab Assignment 9
 * @author Jon-Michael Morgan
 * This class contains attributes for movie information
 */
public class MovieActor {
    private String actorName;
    private String movieName;
    private int year;
    
    //constructor
    public MovieActor(String actorName, String movieName, int year)
    {
        this.actorName = actorName;
        this.movieName = movieName;
        this.year = year;
    }
    
    //method that returns attributes as a string
    public String toString()
    {
        return actorName + " in " + movieName + ", " + year;
    }
    
    //accessors
    public String getActorName()
    {
        return actorName;
    }
    public String getMovieName()
    {
        return movieName;
    }
    public int getYear()
    {
        return year;
    }
}
