import api from "./apiClient";

export const getJamendoTracks = async () => {
    try{
        const response = await api.get("/jamendo/tracks");
        return response.data;
    }catch(err){
        console.error("Error fetching track", err);
        throw err;
    }
};