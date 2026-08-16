package com.jackwave.app.service.impl;

import com.jackwave.app.entity.Song;
import com.jackwave.app.repository.SongRepository;
import com.jackwave.app.service.SongService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SongServiceImpl implements SongService {
    private final SongRepository songRepository;

    public SongServiceImpl(SongRepository songRepository) {
        this.songRepository = songRepository;
    }

    @Override
    public List<Song> getAllSongs(){
        return songRepository.findAll();
    }

    @Override
    public Song getSongById(Long id){
        return songRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Song not found: " + id));
    }
}
