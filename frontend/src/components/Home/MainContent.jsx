import { useEffect, useState } from "react";

import { getSongs } from "../../api/songApi";
import RecentlyPlayed from "./RecentlyPlayed";
import MadeForYou from "./MadeForYou";
import PopularArtists from "./PopularArtists";


function MainContent({ onPlay }){

    const [songs, setSongs] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchSong = async () => {
            try{
                setLoading(true);
                const data = await getSongs();
                setSongs(data);
            }catch(err){
                console.error(err);
                setError("Unable to load songs.");
            }finally{
                setLoading(false);
            }
        };
        fetchSong();
    }, []);

    if( loading ){
        return(
            <div className="flex min-h-100 items-center justify-center text-zinc-400">
                Loading songs...
            </div>
        );
    }

    if (error) {
        return (
            <div className="p-8 text-red-400">
                {error}
            </div>
        );
    }

    return (
        <main className="p-8">

            <h1 className="mb-8 text-4xl font-bold text-white">
                Good evening
            </h1>

            <RecentlyPlayed
                songs={songs}
                onPlay={onPlay}
            />

            <MadeForYou
                songs={songs}
                onPlay={onPlay}
            />

            <PopularArtists
                songs={songs}
            />

        </main>
    );
} 

export default MainContent;