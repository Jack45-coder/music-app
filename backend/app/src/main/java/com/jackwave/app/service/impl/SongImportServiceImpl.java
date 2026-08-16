package com.jackwave.app.service.impl;

import com.jackwave.app.dto.JamendoTrack;
import com.jackwave.app.entity.Album;
import com.jackwave.app.entity.Artist;
import com.jackwave.app.entity.Song;
import com.jackwave.app.repository.AlbumRepository;
import com.jackwave.app.repository.ArtistRepository;
import com.jackwave.app.repository.SongRepository;
import com.jackwave.app.service.JamendoService;
import com.jackwave.app.service.SongImportService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SongImportServiceImpl implements SongImportService {
    private final JamendoService jamendoService;
    private final ArtistRepository artistRepository;
    private final AlbumRepository albumRepository;
    private final SongRepository songRepository;

    public SongImportServiceImpl(
            JamendoService jamendoService,
            ArtistRepository artistRepository,
            AlbumRepository albumRepository,
            SongRepository songRepository
    ) {
        this.jamendoService = jamendoService;
        this.artistRepository = artistRepository;
        this.albumRepository = albumRepository;
        this.songRepository = songRepository;
    }

    @Transactional
    public int importSongs(){
        List<JamendoTrack> tracks = jamendoService.getTracks().getResults();
        int imported = 0;

        for(JamendoTrack track : tracks){
            Long songJamendoId = Long.valueOf(track.getId());

            // Already exists:
            if(songRepository.findByJamendoId(songJamendoId).isPresent()){
                continue;
            }

            // 1. Artist
            Long artistJamendId = Long.valueOf(track.getArtistId());

            Artist artist = artistRepository.findByJamendoId(artistJamendId).orElseGet(
                    () -> {
                        Artist newArtist = new Artist();
                        newArtist.setJamendoId(artistJamendId);
                        newArtist.setName(track.getArtistName());
                        newArtist.setImageUrl(null);
                        return artistRepository.save(newArtist);
                    }
            );

            // 2. Album
            Album album = null;
            if (track.getAlbumId() != null){
                Long albumJamendoId = Long.valueOf(track.getAlbumId());

                album = albumRepository
                        .findByJamendoId(albumJamendoId)
                        .orElseGet(() -> {
                           Album newAlbum = new Album();
                           newAlbum.setJamendoId(albumJamendoId);
                           newAlbum.setTitle(track.getAlbumName());
                           newAlbum.setCover(track.getAlbumImage());
                           newAlbum.setArtist(artist);

                            if (track.getReleaseDate() != null
                                    && !track.getReleaseDate().isBlank()) {

                                newAlbum.setReleaseDate(
                                        LocalDate.parse(track.getReleaseDate())
                                );
                            }

                            return albumRepository.save(newAlbum);
                        });
            }

            // 3. Song
            Song song = new Song();
            song.setJamendoId(songJamendoId);
            song.setTitle(track.getName());
            song.setDuration(track.getDuration());
            song.setAudioUrl(track.getAudio());
            song.setCoverUrl(track.getAlbumImage());

            song.setArtist(artist);
            song.setAlbum(album);

            songRepository.save(song);

            imported++;
        }
        return imported;
    }
}
