import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class Task3 {
    public static void main(String[] args) {
        // Таблицы для хранения рейтингов фильмов и фильмографии актёров
        HashMap<Actor, ArrayList<Movie>> filmography = new HashMap<>();
        HashMap<Movie, Double> ratings = new HashMap<>();

        Movie ivanVasilievichMovie = new Movie("Иван Васильевич меняет профессию", 1973);
        Movie gentlemenOfFortuneMovie = new Movie("Джентльмены удачи", 1971);
        Movie operationYMovie = new Movie("Операция «Ы» и другие приключения Шурика", 1965);
        ratings.put(ivanVasilievichMovie, 8.6);
        ratings.put(gentlemenOfFortuneMovie, 8.5);
        ratings.put(operationYMovie, 8.7);

        Actor aDemyanenko = new Actor("Александр", "Демьяненко");

        ArrayList<Movie> actorMovies = new ArrayList<>();
        actorMovies.add(ivanVasilievichMovie);
        actorMovies.add(operationYMovie);

        filmography.put(aDemyanenko, actorMovies);

        if (filmography.containsKey(new Actor("Александр", "Демьяненко"))) {
            ArrayList<Movie> foundMovies = filmography.get(new Actor("Александр", "Демьяненко"));
            System.out.println("В фильмографии актёра А. Демьяненко найдены следующие фильмы: ");
            for (Movie movie : foundMovies) {
                if (ratings.containsKey(new Movie(movie.title, movie.releaseYear))) {
                    double rating = ratings.get(movie);
                    System.out.println("Фильм " + movie.description() + " с рейтингом " + rating);
                } else {
                    System.out.println("Что-то пошло не так... Проверьте реализацию equals и hashCode в классе Movie.");
                }
            }
        } else {
            System.out.println("Что-то пошло не так... Проверьте реализацию equals и hashCode в классе Actor.");
        }
    }
}
class Actor {
    String firstName;
    String lastName;

    public Actor(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public boolean equals(Object element){
        if (element == null){
            return false;
        }
        if (element == this){
            return true;
        }

        if(element.getClass() != this.getClass()){
            return false;
        }

        if(firstName.equals(((Actor) element).firstName) && lastName.equals(((Actor) element).lastName)){
            return true;
        }
        return false;
    }

    @Override
    public int hashCode(){
        int hash = 17;
        if(firstName != null){
            hash = hash + firstName.hashCode();
        }
        hash = hash * 31;
        if (lastName != null){
            hash = hash + lastName.hashCode();
        }
        return hash;
    }
}

class Movie {
    String title; // название фильма
    int releaseYear; // год выхода на экраны
    public Movie(String title, int releaseYear){
        this.title = title;
        this.releaseYear = releaseYear;
    }
    @Override
    public boolean equals(Object element){
        if (element == null){
            return false;
        }
        if (element == this){
            return true;
        }
        if (this.getClass() != element.getClass()){
            return false;
        }
        if (this.title.equals(((Movie) element).title) && this.releaseYear == ((Movie) element).releaseYear ){
            return true;
        }
        return false;
    }
    @Override
    public int hashCode(){
        return Objects.hash(title, releaseYear);
    }

    public String description() { // метод для вывода описания фильма
        return '"' + title + "\" (" + releaseYear + " год)";
    }
}