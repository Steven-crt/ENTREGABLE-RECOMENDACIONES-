package com.streamflix.service;

import com.streamflix.model.User;
import com.streamflix.model.Movie;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    // Sample in-memory data store
    private List<User> users = new ArrayList<>();
    private List<Movie> movies = new ArrayList<>();

    public RecommendationService() {
        loadSampleData();
    }

    private void loadSampleData() {
        // Users
        users.add(new User(1L, "Ana", Arrays.asList(101L, 102L)));
        users.add(new User(2L, "Luis", Arrays.asList(102L, 103L)));
        users.add(new User(3L, "Juan", Arrays.asList(101L, 104L)));

        // Movies
        movies.add(new Movie(101L, "Película A", "Acción", 4.5, 2020));
        movies.add(new Movie(102L, "Película B", "Comedia", 3.8, 2019));
        movies.add(new Movie(103L, "Película C", "Drama", 4.2, 2021));
        movies.add(new Movie(104L, "Película D", "Ciencia Ficción", 4.9, 2022));
    }

    // Collaborative Filtering Example
    public List<Movie> getRecommendations(Long userId) {
        User user = users.stream().filter(u -> u.getId().equals(userId)).findFirst().orElse(null);
        if (user == null) return Collections.emptyList();

        Set<Long> userWatched = new HashSet<>(user.getWatchedMovieIds());

        // Find similar users (by overlap of watched movies), sorted descending
        List<User> similarUsers = users.stream()
            .filter(u -> !u.getId().equals(userId))
            .sorted((u1, u2) -> {
                Set<Long> s1 = new HashSet<>(u1.getWatchedMovieIds());
                Set<Long> s2 = new HashSet<>(u2.getWatchedMovieIds());
                int common1 = (int) userWatched.stream().filter(s1::contains).count();
                int common2 = (int) userWatched.stream().filter(s2::contains).count();
                return Integer.compare(common2, common1); // descending
            })
            .limit(3)
            .collect(Collectors.toList());

        // Aggregate recommendations from similar users
        Set<Long> recommendedIds = new HashSet<>();
        for (User simUser : similarUsers) {
            recommendedIds.addAll(simUser.getWatchedMovieIds());
        }
        recommendedIds.removeAll(userWatched); // avoid seen movies

        List<Movie> recommendedMovies = movies.stream()
            .filter(m -> recommendedIds.contains(m.getId()))
            .filter(m -> m.getRating() > 3.0) // simple filter for demo
            .collect(Collectors.toList());

        // Recursive selection - keep top 5 by rating
        return selectTop(recommendedMovies, 5);
    }

    private List<Movie> selectTop(List<Movie> movies, int count) {
        if (count <= 0 || movies.isEmpty()) return Collections.emptyList();
        Movie top = movies.stream().max(Comparator.comparing(Movie::getRating)).orElse(null);
        if (top == null) return Collections.emptyList();
        List<Movie> rest = new ArrayList<>(movies);
        rest.remove(top);
        List<Movie> result = new ArrayList<>();
        result.add(top);
        result.addAll(selectTop(rest, count - 1));
        return result;
    }

    // getters/setters for users and movies (for demo purpose)
    public List<User> getUsers() { return users; }
    public void setUsers(List<User> users) { this.users = users; }

    public List<Movie> getMovies() { return movies; }
    public void setMovies(List<Movie> movies) { this.movies = movies; }
}
