function ArtistCard({ artist }){

    return(
        <div className="w-37.5 shrink-0 cursor-pointer text-center">
            <div className="mx-auto h-32 w-32 overflow-hidden rounded-full bg-zinc-800">
                {artist.imageUrl ? (
                    <img
                        src={artist.imageUrl}
                        alt={artist.name}
                        className="h-full w-full object-cover"
                    />
                ):(
                    <div className="flex h-full w-full items-center justify-center text-4xl">
                        🎤
                    </div>
                )}
            </div>

            <h3 className="mt-3 truncate font-medium text-white">
                {artist.name}
            </h3>

            <p className="text-sm text-zinc-500">
                Artist
            </p>

        </div>
    );
}

export default ArtistCard;