function MixCard({}){

    return(
        <div
            onClick = {() => mix.song && onplay(mix.song)}
            className="griup w-55 shrink-0 cursor-pointer"
        >
            <div>
                <img
                    src={mix.image}
                    alt={mix.title}
                    className="aspect-square w-full object-cover transition duration-300 group-hover:scale-105"
                />

                {mix.song && (
                    <button
                        onClick={(e) =>{
                            e.stopPropagation();
                            onPlay(mix.song);
                        }}
                        className="absolute bottom-3 right-3 flex h-11 w-11 items-center justify-center rounded-full bg-green-500 text-black opacity-0 transition group-hover:opacity-100"
                    >
                         ▶
                    </button>
                )}
            </div>

            <h3 className="mt-3 font-bold text-white">
                {mix.title}
            </h3>

            <p className="mt-1 text-sm text-zinc-400">
                {mix.discription}
            </p>
        </div>
    );
}