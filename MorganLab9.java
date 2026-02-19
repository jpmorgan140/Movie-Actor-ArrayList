package csci2011.morganlab9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

/**
 *CSCI 2011 Lab Assignment 9
 * @author Jon-Michael Morgan
 * This program will allow the user to enter movie-actor info, 
 * display everything entered, display unique movies, and unique actors
 */
public class MorganLab9 {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        ArrayList<MovieActor> movie = new ArrayList<>();
        boolean keepGoing = true;
        while (keepGoing)
        {
            movie.add(readMovieActor());
            System.out.println("Enter another? (y/n)");
            String ans = keyboard.next();
            if (ans.equalsIgnoreCase("n"))
                keepGoing = false;
            else if (ans.equalsIgnoreCase("y"))
                keepGoing = true;
            else
            {
                System.out.println("");
                System.out.println("Invalid choice");
                System.exit(0);
            }
        }
        
        System.out.println("");
        System.out.println("ArrayList contents: ");
        for (int i = 0; i < movie.size(); i++)
        {
            System.out.println(movie.toArray()[i].toString());
        }
        
        System.out.println("");
        System.out.println("Unique movies: ");
        displayMovies(movie);
        
        System.out.println("");
        System.out.println("Unique actors: ");
        displayActors(movie);
        
    }
    
    //this class will prompt user for movie info and create a MovieActor object
    public static MovieActor readMovieActor()
    {
        MovieActor newMovie;
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter movie-actor information.");
        System.out.println("Enter name of actor: " );
        String name = keyboard.nextLine();
        System.out.println("Enter name of movie: ");
        String movie = keyboard.nextLine();
        System.out.println("Enter movie release year: ");
        int year = keyboard.nextInt();
        return newMovie = new MovieActor(name, movie, year);
    }
    
    //this class will create a hashmap for each unique movie in the arraylist
    public static void displayMovies(ArrayList<MovieActor> movies)
    {
        HashMap<String, Integer> movieYear = new HashMap<>();
        for (int i = 0; i < movies.size(); i++)
        {
            String movie = movies.get(i).getMovieName();
            int year = movies.get(i).getYear();
            movieYear.put(movie, year);
        }   
        for (var entry : movieYear.entrySet())
        {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
    
    //this class will extract the actor name into a hashset and print all values
    public static void displayActors(ArrayList<MovieActor> movies)
    {
        HashSet<String> actors = new HashSet<>();
        for (int i = 0; i < movies.size(); i++)
        {
            String actor = movies.get(i).getActorName();
            actors.add(actor);
        }        
        for (int i = 0; i < actors.size(); i++)
        {
            System.out.println(actors.toArray()[i]);
        }
    }
}
