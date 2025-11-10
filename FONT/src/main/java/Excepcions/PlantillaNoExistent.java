package Excepcions;

public class PlantillaNoExistent extends RuntimeException {
    public PlantillaNoExistent(Integer idPlantilla) {
        super("la plantilla amb id: "+idPlantilla+" no existeix");
    }
}
