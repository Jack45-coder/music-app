package com.jackwave.app.service;

import com.jackwave.app.entity.Song;

import java.util.List;

public interface SongService {
    List<Song> getAllSongs();

    Song getSongById(Long id);
}
