import ArtistCard from "./ArtistCard";

function PopularArtists({ songs }) {

    const artistsMap = new Map();

    songs.forEach((song) => {

        if (song.artist) {

            if (!artistsMap.has(song.artist.id)) {
                artistsMap.set(song.artist.id, song.artist);
            }

        }

    });

    const artists = Array.from(artistsMap.values());

    return (
        <section className="mb-10">

            <div className="mb-4 flex items-center justify-between">

                <h2 className="text-2xl font-bold text-white">
                    Popular artists
                </h2>

                <button className="text-sm text-zinc-400 hover:text-white">
                    Show all
                </button>

            </div>

            <div className="flex gap-8 overflow-x-auto pb-3">

                {artists.map((artist) => (
                    <ArtistCard
                        key={artist.id}
                        artist={artist}
                    />
                ))}

            </div>

        </section>
    );
}

export default PopularArtists;