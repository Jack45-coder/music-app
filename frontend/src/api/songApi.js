import api from "./apiClient";

export const getSongs = async () => {
    try {
        const response = await api.get("/songs");
        return response.data;
    }catch(err){
        console.error("Error fetching songs:", err);
        throw err;
    }
};

export const getSongById = async (id) => {
    try{
        const response = await api.get(`/songs/${id}`);
        return response.data;
    }catch(err){
        console.error(`Error fetching song with id ${id}:`, err);
        throw err;

    }
};  
