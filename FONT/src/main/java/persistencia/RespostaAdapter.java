package persistencia;

import com.google.gson.*;
import domini.*;
import dto.RespostaDTO;

import java.lang.reflect.Type;
import java.util.Set;

public class RespostaAdapter implements JsonSerializer<Resposta<?>>, JsonDeserializer<Resposta<?>> {
    private final Gson gson = new Gson();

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
