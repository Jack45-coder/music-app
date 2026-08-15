package com.jackwave.app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JamendoTrack {
    private String id;
    private String name;
    private Integer duration;

    @JsonProperty("artist_id")
    private String artistId;

    @JsonProperty("artist_name")
    private String artistName;

    @JsonProperty("album_id")
    private String albumId;

    @JsonProperty("album_name")
    private String albumName;

    @JsonProperty("album_image")
    private String albumImage;

    @JsonProperty("releasedate")
    private String releaseDate;

    private String audio;

    private String audiodownload;

}
