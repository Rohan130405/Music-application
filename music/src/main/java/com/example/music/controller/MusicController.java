package com.example.music.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.music.entity.Music;
import com.example.music.service.MusicService;

@Controller
public class MusicController {

	@Autowired
	MusicService ms;
	
	@GetMapping("/music")
	@ResponseBody
	public List<Music> getmusic(){
		return (List<Music>) ms.getmusic();
	}
	@PostMapping("/music")
	@ResponseBody
	public Music insert(@RequestBody Music music) {
		return ms.insert(music);
	}
	
}
