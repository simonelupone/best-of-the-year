package org.lessons.java.best_of_the_year.controller;

import java.util.ArrayList;
import java.util.List;

import org.lessons.java.best_of_the_year.classes.Movie;
import org.lessons.java.best_of_the_year.classes.Song;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/")
public class HomeController {

    @GetMapping("/")
    public String home(@RequestParam(name = "name", required = false, defaultValue = "User") String name,
            Model model) {
        model.addAttribute("name", name);
        return "home";
    }

    @GetMapping("/movies")
    public String movies(Model model) {
        model.addAttribute("title", "Best Movies of 1993");
        model.addAttribute("movies", getMovies());
        return "movies";
    }

    @GetMapping("/movies/{id}")
    public String movieDetail(@PathVariable int id, Model model) {
        Movie movie = getMovies().stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("movie", movie);
        return "detail";
    }
    

    @GetMapping("/songs")
    public String songs(Model model) {
        model.addAttribute("title", "Top Songs of 1993");
        model.addAttribute("songs", getSongs());
        return "songs";
    }

    @GetMapping("/songs/{id}")
    public String songDetail(@PathVariable int id, Model model) {
        Song song = getSongs().stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("song", song);
        return "detail";
    }

    private List<Movie> getMovies() {
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie(1, "Jurassic Park", 1993, "Adventure/Sci-Fi", 127, 9));
        movies.add(new Movie(2, "Schindler's List", 1993, "Drama/History", 195, 10));
        movies.add(new Movie(3, "Mrs. Doubtfire", 1993, "Comedy/Drama", 125, 8));
        movies.add(new Movie(4, "Philadelphia", 1993, "Drama", 125, 9));
        movies.add(new Movie(5, "Groundhog Day", 1993, "Comedy/Fantasy", 101, 8));
        return movies;
    }

    private List<Song> getSongs() {
        List<Song> songs = new ArrayList<>();
        songs.add(new Song(1, "I Will Always Love You", "Whitney Houston", "The Bodyguard", 1993, "Pop", "4:31"));
        songs.add(new Song(2, "What's Up?", "4 Non Blondes", "Bigger, Better, Faster, More!", 1993, "Rock", "4:16"));
        songs.add(new Song(3, "All That She Wants", "Ace of Base", "Happy Nation", 1993, "Pop", "3:31"));
        songs.add(new Song(4, "Mr. Vain", "Culture Beat", "Serenity", 1993, "Eurodance", "4:17"));
        songs.add(new Song(5, "No Limit", "2 Unlimited", "No Limits!", 1993, "Eurodance", "3:15"));
        return songs;
    }
}
