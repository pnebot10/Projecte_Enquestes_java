package domini;

import java.util.ArrayList;
import java.util.List;

public interface IntClustering {
    //que ha de retornar un cluster?
    public List<Cluster> analitzar(ArrayList<Pregunta> preguntes);
}
