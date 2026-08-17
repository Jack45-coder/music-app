function SongCard({song, onPlay}){
    return(
        <div className="group w-45 shrink-0">
            <div className="relative aspect-square overflow-hidden rounded-lg bg-zinc-800">
                <img 
                    src={song.coverUrl} 
                    alt={song.title}  
                    className="h-full w-full object-cover"
                />

                <button
                   onClick={() => onPlay(song)}
                   className="absolute bottom-3 right-3 flex h-12 w-12 items-center justify-center rounded-full bg-green-500 text-black opacity-0 shadow-lg transition group-hover:opacity-100 hover:scale-105"

                >
                    ▶
                </button>
            </div>
            <h3 className="mt-3 truncate font-semibold text-white">
                {song.title}
            </h3>

            <p className="truncate text-sm text-zinc-400">
                {song.artist?.name || "Unknown Areist"}
            </p>
        </div>
    );
}

export default SongCard;