package persistencia;

import com.google.gson.*;
import domini.*;
import dto.RespostaDTO;

import java.lang.reflect.Type;
import java.util.Set;

/**
 * Adaptador per serialitzar i deserialitzar objectes de tipus Resposta amb Gson.
 * Per a guardar un anàlisi necessitem guardar les respostes de les preguntes que estan
 * com un arraylist de {@code Resposta<?>}, però com que Resposta és una classe abstracta,
 * cal un adaptador per a que Gson pugui serialitzar i deserialitzar correctament.
 */
public class RespostaAdapter implements JsonSerializer<Resposta<?>>, JsonDeserializer<Resposta<?>> {
    /** Instància de Gson per a la serialització i deserialització */
    private final Gson gson = new Gson();
    /**
     * Constructor per defecte de l'adaptador de respostes.
     */
    public RespostaAdapter() {}

    /**
     * Deserialitza un element JSON en un objecte Resposta.
     *
     * @param json      L'element JSON a deserialitzar.
     * @param typeOfT   El tipus de l'objecte a deserialitzar.
     * @param context   El context de deserialització.
     * @return L'objecte Resposta deserialitzat.
     * @throws JsonParseException Si hi ha un error durant la deserialització.
     */
    @Override
    public Resposta<?> deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        RespostaDTO dto = context.deserialize(json, RespostaDTO.class);

        Resposta<?> r = null;
        String tipusR = dto.getTipus();
        String resposta = dto.getResposta();
        int pId = dto.getIdPregunta();

        switch (tipusR) {
            case "RespostaNumeric":
                PreguntaNumeric pn = new PreguntaNumeric(pId, null, false);
                r = new RespostaNumeric(null, pn, null);
                Double v = gson.fromJson(resposta, Double.class);
                ((RespostaNumeric) r).setAnswer(v);
                break;
            case "RespostaText":
                PreguntaText pt = new PreguntaText(pId, null, false);
                r = new RespostaText(null, pt, null);
                String s = gson.fromJson(resposta, String.class);
                ((RespostaText) r).setAnswer(s);
                break;
            case "RespostaNoOrdenadaMultiple":
                PreguntaNoOrdenadaMultiple pnom = new PreguntaNoOrdenadaMultiple(pId, null, false, null);
                r = new RespostaNoOrdenadaMultiple(null, pnom, null);
                Set<String> arr = gson.fromJson(resposta, new com.google.gson.reflect.TypeToken<Set<String>>(){}.getType());
                ((RespostaNoOrdenadaMultiple) r).setAnswer(arr);
                break;
            case "RespostaNoOrdenadaUnica":
                PreguntaNoOrdenadaUnica pnou = new PreguntaNoOrdenadaUnica(pId, null, false, null);
                r = new RespostaNoOrdenadaUnica(null, pnou, null);
                String val = gson.fromJson(resposta, String.class);
                ((RespostaNoOrdenadaUnica) r).setAnswer(val);
                break;
            case "RespostaOrdenada":
                PreguntaOrdenada po = new PreguntaOrdenada(pId, null, false, null);
                r = new RespostaOrdenada(null, po, null);
                if (resposta.equals("null")) {
                    r.setAnswer(null);
                    break;
                }
                int valO = gson.fromJson(resposta, Integer.class);
                ((RespostaOrdenada) r).setAnswer(valO);
                break;
            default:
                throw new JsonParseException("Tipus de resposta desconegut: " + tipusR);
        }
        return r;
    }
    /**
     * Serialitza un objecte Resposta en un element JSON.
     *
     * @param src       L'objecte Resposta a serialitzar.
     * @param typeOfSrc El tipus de l'objecte a serialitzar.
     * @param context   El context de serialització.
     * @return L'element JSON serialitzat.
     */
    @Override
    public JsonElement serialize(Resposta<?> src, Type typeOfSrc, JsonSerializationContext context) {
        int idPregunta = -1;
        String nomUser = null;
        if (src.getPregunta() != null) idPregunta = src.getPregunta().getIdPregunta();
        if (src.getUsuari() != null) nomUser = src.getUsuari().getUsername();

        String tipusResposta = src.getClass().getSimpleName();
        String resposta = gson.toJson(src.getAnswer());
        RespostaDTO dto = new RespostaDTO(idPregunta, tipusResposta, resposta, nomUser);
        return context.serialize(dto);
    }


}
