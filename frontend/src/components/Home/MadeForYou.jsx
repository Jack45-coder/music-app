import MixCard from "./MixCard";

function MadeForYou({ songs, onPlay }){

    const mixes = [
        {
            title: "Daily Mix 1",
            description: "Your favorite songs and more",
            image: songs[0]?.coverUrl,
            song: songs[0],
        },
        {
            title: "Daily Mix 2",
            description: "Fresh music for you",
            image: songs[1]?.coverUrl,
            song: songs[1],
        },
        {
            title: "Daily Mix 3",
            description: "Songs you might like",
            image: songs[2]?.coverUrl,
            song: songs[2],
        },
        {
            title: "Daily Mix 4",
            description: "Your music mix",
            image: songs[3]?.coverUrl,
            song: songs[3],
        },
    ];

    const validMixes = mixes.filter((mix) => mix.image);

    return(
        <section className="mb-10">
            <div mb-4 flex-center justify-between>
                <h2 className="text-2xl font-bold text-white">
                    Made For You
                </h2>
                <button className="text-sm text-zinc-400 hover:text-white">
                    Show All
                </button>
            </div>
            <div className="flex gap-5 overflow-x-auto pb-3">
                {validMixes.map((mix) => (
                    <MixCard
                        key={mix.title}
                        mix={mix}
                        onPlay={onPlay}
                    />
                ))}

            </div>

        </section>
    );
}

export default MadeForYou;