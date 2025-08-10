package com.example.music.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.music.entity.Music;
import com.example.music.repo.MusicRepository;

@Service
public class MusicService {
 
	@Autowired
	MusicRepository mr;
	
	public Music insert(Music music) {
		mr.save(music);
		return music;
		
	}
	
	public Iterable<Music> getmusic(){
		Iterable<Music> re=mr.findAll();
		
		return re;
	}
}
