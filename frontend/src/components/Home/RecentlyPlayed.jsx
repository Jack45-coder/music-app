import SongCard from "./SongCard";

function RecentlyPlayed({song, onPlay}){

    return(
        <section className="mb-10">
            <div className="mb-4 flex items-center justify-between">
                <h2 className="text-2xl font-bold text-white">
                    Recently Played
                </h2>
                <button className="text-sm text-zinc-400 hover:text-white">
                    Show all
                </button>
            </div>
            <div className="flex gap-5 overflow-auto pb-3">
                {song.map((song) => (
                    <SongCard
                       key={song.id}
                       song={song}
                       onPlay={onPlay}
                    />
                ))}
            </div>
        </section>
    );
}

export default RecentlyPlayed;