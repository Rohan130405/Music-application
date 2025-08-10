package com.example.music.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Music {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String song;
    private String path;  
    private String singer;
    private String movie;

    // Getter and Setter for id
    public Music() {
    	
    }
    public Music(Long id,String song,String path,String singer,String movie) {
    	super();
    	this.id=id;
    	this.song=song;
    	this.path=path;
    	this.movie=movie;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // Getter and Setter for song
    public String getSong() {
        return song;
    }

    public void setSong(String song) {
        this.song = song;
    }

    // Getter and Setter for path
    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    // Getter and Setter for singer
    public String getSinger() {
        return singer;
    }

    public void setSinger(String singer) {
        this.singer = singer;
    }

    // Getter and Setter for movie
    public String getMovie() {
        return movie;
    }

    public void setMovie(String movie) {
        this.movie = movie;
    }
}
