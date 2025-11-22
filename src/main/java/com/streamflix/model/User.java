package com.streamflix.model;

import java.util.ArrayList;
import java.util.List;

public class User {
    private Long id;
    private String name;
    private List<Long> watchedMovieIds = new ArrayList<>();

    public User() {}

    public User(Long id, String name, List<Long> watchedMovieIds) {
        this.id = id;
        this.name = name;
        if (watchedMovieIds != null) this.watchedMovieIds = watchedMovieIds;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Long> getWatchedMovieIds() {
        return watchedMovieIds;
    }

    public void setWatchedMovieIds(List<Long> watchedMovieIds) {
        this.watchedMovieIds = watchedMovieIds;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", watchedMovieIds=" + watchedMovieIds +
                '}';
    }
}
