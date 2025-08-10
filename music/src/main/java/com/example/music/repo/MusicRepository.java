package com.example.music.repo;

import org.springframework.data.repository.CrudRepository;

import com.example.music.entity.Music;


public interface MusicRepository extends CrudRepository<Music,Long>{

}
