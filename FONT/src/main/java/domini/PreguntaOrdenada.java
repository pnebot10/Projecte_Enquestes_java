package domini;

import java.util.ArrayList;
import Excepcions.*;
/**
 * Representa una pregunta de tipus ordenada dins d'una enquesta.
 *
 * <p>Aquesta classe és una subclasse de {@link Pregunta} i implementa
 * el comportament específic per a preguntes on la resposta és escollida
 * entre un llistat d'opcions de grau de satisfacció</p>
 */
public class PreguntaOrdenada extends Pregunta {
    /**Llistat d'opcions disponibles per a la pregunta ordenada.*/
    private ArrayList<String> opcions;
    /**Llistat de respostes ordenades associades a aquesta pregunta.*/
    private ArrayList<RespostaOrdenada> respostesOrdenades;

    /**
     * Constructor per defecte
     */
    public PreguntaOrdenada() {
        super();
        this.respostesOrdenades = new ArrayList<>();
        this.opcions = new ArrayList<>();
    }

    /**
     * Constructor amb parametres
     * @param pregunta Enunciat de la pregunta
     * @param obligatori Indica si la pregunta es obligatoria
     * @param op Opcions disponibles per a la pregunta ordenada
     */
    public PreguntaOrdenada(String pregunta, boolean obligatori, ArrayList<String> op) {
        super(pregunta, obligatori);
        this.opcions = op;
        this.respostesOrdenades = new ArrayList<>();
    }

    /**
     * Constructor amb parametres
     * @param id Identificador de la pregunta
     * @param pregunta Enunciat de la pregunta
     * @param obligatori Indica si la pregunta es obligatoria
     * @param op Opcions disponibles per a la pregunta ordenada
     */
    public PreguntaOrdenada(int id, String pregunta, boolean obligatori, ArrayList<String> op) {
        super(id, pregunta, obligatori);
        this.opcions = op;
        this.respostesOrdenades = new ArrayList<>();
    }

    /**
     * Constructor amb parametres
     * @param opcions Opcions disponibles per a la pregunta ordenada
     * @param pregunta Enunciat de la pregunta
     * @param obligatori Indica si la pregunta es obligatoria
     */
    public PreguntaOrdenada(ArrayList<String> opcions, String pregunta, boolean obligatori) {
        super(pregunta, obligatori);
        this.opcions = opcions;
        this.respostesOrdenades = new ArrayList<>();
    }

    /**
     * Esborra totes les respostes associades a aquesta pregunta.
     * També elimina la relació entre resposta i l'usuari que ha respost la pregunta.
     */
    public void esborrarPregunta() {
        for (RespostaOrdenada r : respostesOrdenades) {
            r.esborrarResposta();
        }
        respostesOrdenades.clear();
    }

    /**
     * Getter
     * @return Opcions disponibles per a respondre a la pregunta ordenada
     */
    public ArrayList<String> getOpcions() {
        return opcions;
    }

    /**
     * Setter
     * @param opcions Opcions disponibles per a respondre a la pregunta ordenada
     */
    public void setOpcions(ArrayList<String> opcions) {
        this.opcions = opcions;
    }

    /**
     * Afegeix una opcio a les opcions disponibles per a respondre a la pregunta ordenada
     * @param opcio Opcio a afegir
     */
    public void setOpcio(String opcio) {
        opcions.add(opcio);
    }

    /**
     * Calcula la distancia entre dues respostes ordenades
     * @param rUser1 Resposta de l'usuari 1 de tipus ordenada
     * @param rUser2 Resposta de l'usuari 2 de tipus ordenada
     * @return Distancia entre les dues respostes ordenades
     * Retorna 0 si no hi ha opcions per evitar divisió per zero.
     * Retorna 0 si les dues respostes son nulles.
     * Retorna 1 si una de les dues respostes es nulla.
     * Retorna un valor entre 0 i 1 seguint la formula |r1 - r2| / (max)
     * on max es el nombre d'opcions disponibles per a la pregunta ordenada,
     * en cas contrari.
     */
    public double distance(Resposta<?> rUser1, Resposta<?> rUser2) {
        // Evitem divisió per zero tot i que no hauria de passar mai
        if (opcions.isEmpty() ||opcions.size() == 1) return 0.0;
        else if (rUser1 == null && rUser2 == null) return 0.0;
        else if (rUser1 == null || rUser2 == null) return 1.0;
        else if (rUser1.getAnswer() == null && rUser2.getAnswer() == null) return 0.0;
        else if (rUser1.getAnswer() == null || rUser2.getAnswer() == null) return 1.0;

        RespostaOrdenada r1 = (RespostaOrdenada) rUser1;
        RespostaOrdenada r2 = (RespostaOrdenada) rUser2;

        //numero max es n
        double max = opcions.size();
        //Cost O(1)
        return Math.abs(r1.getAnswer() - r2.getAnswer()) / (max-1);
    }

    /**
     * Calcula el centroid de les respostes ordenades
     * @param respostes Llista de respostes ordenades
     * @return Resposta ordenada que representa el centroid de les respostes donades
     * El centroid es calcula trobant la resposta que es repeteix mes vegades (moda).
     */
    @Override
    public Resposta<?> calculaCentroid(ArrayList<Resposta<?>> respostes) {
        //Guardem comptadors per saber la moda
        ArrayList<Integer> res = new ArrayList<>();
        RespostaOrdenada r1 = new RespostaOrdenada(null, this, null);
        if (respostes == null || respostes.isEmpty()) return r1;

        //Inicialitzem el vector a 0
        //Cost O(k) sent k el nombre d'opcions
        for (int i = 0; i < opcions.size(); i++) {
            res.add(0);
        }

        /*
        Per cada resposta agafem el numero anterior i li sumem 1
        Com sabem que son enters ho podem fer aixi.
        Cost O(m) sent m el nombre d'usuaris que han respost -> num. respostes
        */
        for (int i = 0; i < respostes.size(); ++i) {
            RespostaOrdenada r2 = (RespostaOrdenada) respostes.get(i);
            if (r2 == null) continue;
            if (r2.getAnswer() == null) continue;
            res.set(r2.getAnswer()-1, res.get(r2.getAnswer()-1) + 1);
        }

        int max = 0;
        int idx = -1;
        //Busquem la posicio amb mes respostes
        //Cost O(k) sent k el nombre d'opcions
        for (int i = 0; i < res.size(); i++) {
            if (max < res.get(i)) {
                max = res.get(i);
                idx = i;
            }
        }

        if (idx != -1) r1.setAnswer(idx+1);
        //Cost total O(m + k)
        return r1;
    }

    /**
     * Crea una nova resposta per a aquesta pregunta de tipus ordenada.
     * @param resp objecte que conté la resposta que es vol crear.
     * @param u Usuari que ha respost la pregunta.
     * @return La resposta creada i associada a aquesta pregunta.
     */
    public Resposta<?> crearResposta(Object resp,Usuari u) {
        Integer respostaint = Integer.parseInt(String.valueOf(resp));

        RespostaOrdenada ro = new RespostaOrdenada(respostaint, this, u);
        respostesOrdenades.add(ro);
        return ro;
    }

    /**
     * Verifica si una resposta és vàlida segons les regles de la pregunta.
     * @param resp l'objecte resposta que es vol validar.
     * @return {@code true} si la resposta és vàlida.
     * @throws FormatRespostaIncorrecte si la resposta no compleix els requisits específics de format.
     */
    public boolean isRespostaValida(Object resp)throws FormatRespostaIncorrecte, NumberFormatException {
        Integer respostaint = Integer.valueOf(String.valueOf(resp));
        if(respostaint < 1 || respostaint > opcions.size()) {
            throw new FormatRespostaIncorrecte("L'opció triada no és vàlida per a aquesta pregunta ordenada: "+getQuestion()+"\nLes opcions son: "+getOpcions());
        }
        return true;
    }

    @Override
    /**
     * Associa una resposta existent a aquesta pregunta.
     * @param r Resposta que es vol associar, si és de tipus RespostaOrdenada.
     */
    public void associarResposta(Resposta<?> r) {
        if (r instanceof RespostaOrdenada) {
            RespostaOrdenada ro = (RespostaOrdenada) r;
            respostesOrdenades.add(ro);
        }
    }

    @Override
    /**
     * Retorna totes les respostes associades a aquesta pregunta.
     * @return Una llista amb totes les respostes de tipus RespostaOrdenada.
     */
    public ArrayList<Resposta<?>> getRespostes() {
        return new ArrayList<Resposta<?>>(respostesOrdenades);
    }

    @Override
    /**
     * Desassocia una resposta d'aquesta pregunta.
     * @param r Resposta que es vol desassociar de la pregunta.
     */
    public void desassociarResposta(Resposta<?> r) {
        if (r instanceof RespostaOrdenada) respostesOrdenades.remove((RespostaOrdenada) r);
    }

    /**
     * Retorna la informació de la pregunta en format exportable.
     * @return Cadena de text que conté el tipus de pregunta, el text, si és obligatòria,
     * el nombre d’opcions i cadascuna de les opcions disponibles, separats pel delimitador "/_/".
     */
    public String getInfoExportar(){
        //pregunta/_/obligatoria/_/numop/_/op1/_/...
        StringBuilder info = new StringBuilder();
        String aux = "/_/";
        String ob = String.valueOf(getObligatori());
        info.append(aux).append("PreguntaOrdenada").append(aux).append(getQuestion()).append(aux).append(ob).append(aux);
        info.append(String.valueOf(opcions.size()));
        for (String opcio : opcions) {
            info.append(aux).append(opcio);
        }
        return info.toString();
    }

    /**
     * Permet obtenir la informació de la pregunta en format string.
     * @param mostrarResposta boolea q ens indica si volem imprimir les respostes
     * @param username string que ens indica l'username de l'usuari del que volem imprimir la resposta
     * @return la informació de la pregunta en format String.
     */
    public String preguntaToString(boolean mostrarResposta, String username) {
        String res = "idPregunta = " + getIdPregunta() + " pregunta: " + getQuestion() + " obligatoria: " + getObligatori() + " opcions: ";
        for(String op: opcions){
            res += op + " ";
        }
        if(mostrarResposta){
            for (Resposta r : respostesOrdenades) {
                if (r.getUsuari().getUsername().equals(username)) {
                    res += "la resposta es ";
                    res += r.answerToString();
                }
            }
        }
        return res;
    }

}
