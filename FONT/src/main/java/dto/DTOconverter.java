package dto;

import domini.*;

import java.io.IOException;
import java.util.*;

public class DTOconverter {
    private static DTOconverter dtoconverter;

    private DTOconverter() {}

    public static DTOconverter getInstance() {
        if (dtoconverter == null) dtoconverter = new DTOconverter();
        return dtoconverter;
    }

    public EnquestaDTO plantillaToDTOEnquesta(Plantilla p) {
        return new EnquestaDTO(p.getIdPlantilla(), p.getNomPlantilla(), null, preguntesToDTOs(p.getPreguntes()));
    }

    public ArrayList<PreguntaDTO> preguntesToDTOs(ArrayList<Pregunta> preguntas) {
        ArrayList<PreguntaDTO> preguntaDTO = new ArrayList<>();
        for (Pregunta p : preguntas) {
            preguntaDTO.add(preguntaToDTO(p));
        }
        return preguntaDTO;
    }

    public PreguntaDTO preguntaToDTO(Pregunta p) {
        String tipus = p.getClass().getSimpleName().replace("Pregunta", "").toUpperCase();
        List<String> opcions = null;
        if (p instanceof PreguntaNoOrdenada) {
            opcions = ((PreguntaNoOrdenada) p).getOpcions().stream().toList();
        } else if (p instanceof PreguntaOrdenada) {
            opcions = ((PreguntaOrdenada) p).getOpcions();
        }

        return new PreguntaDTO (p.getIdPregunta(), p.getQuestion(), p.getObligatori(), tipus, opcions);
    }

    public EnquestaDTO atributsEnquestaToDTO(Enquesta e) {
        return new EnquestaDTO(e.getId(), e.getNom(), e.getDesc());
    }

    public Enquesta dtoToEnquestaBuida(EnquestaDTO edto) {
        return new Enquesta(edto.getId(), edto.getNom(), edto.getDesc());
    }

    public Pregunta construirPreguntaDesdeDTO(PreguntaDTO dto) throws IOException {

        String tipus = dto.getTipus().toUpperCase();
        // Opcions només si el tipus les necessita
        ArrayList<String> opcions = null;
        if (tipus.equals("ORDENADA")
                || tipus.equals("NOORDENADAUNICA")
                || tipus.equals("NOORDENADAMULTIPLE")) {
            opcions = new ArrayList<>(dto.getOpcions());
        }

        switch (tipus) {

            case "TEXT":
                return new PreguntaText(
                        dto.getIdPregunta(),
                        dto.getQuestion(),
                        dto.isObligatoria()
                );

            case "NUMERIC":
                return new PreguntaNumeric(
                        dto.getIdPregunta(),
                        dto.getQuestion(),
                        dto.isObligatoria()
                );

            case "ORDENADA":
                return new PreguntaOrdenada(
                        dto.getIdPregunta(),
                        dto.getQuestion(),
                        dto.isObligatoria(),
                        opcions
                );

            case "NOORDENADAUNICA":
                return new PreguntaNoOrdenadaUnica(
                        dto.getIdPregunta(),
                        dto.getQuestion(),
                        dto.isObligatoria(),
                        opcions
                );

            case "NOORDENADAMULTIPLE": // corregido para coincidir con el DTO
                return new PreguntaNoOrdenadaMultiple(
                        dto.getIdPregunta(),
                        dto.getQuestion(),
                        dto.isObligatoria(),
                        opcions
                );

            default:
                throw new IOException("Tipus de pregunta desconegut: " + tipus);
        }
    }

    public RespostaDTO respostaToDTO(Resposta<?> r, String username, int idPregunta) {
        String tipusResposta = r.getClass().getSimpleName().replace("Resposta", "").toUpperCase();
        return new RespostaDTO(idPregunta, tipusResposta , r.answerToString(), username);
    }

    public Resposta<?> construirRespostaDesDeString(RespostaDTO rdto, Pregunta p) throws IOException {
        String valor = rdto.getResposta();
        try {
            if (p instanceof PreguntaText pt) {
                return new RespostaText(valor, pt, null);
            }


            if (p instanceof PreguntaNumeric pn) {
                Double num = Double.parseDouble(valor);
                pn.setvMax(num);
                pn.setvMin(num);
                return new RespostaNumeric(num, pn, null);
            }

            if (p instanceof PreguntaOrdenada po) {
                int num = po.getOpcions().indexOf(valor) + 1;
                return new RespostaOrdenada(num, po, null);
            }

            if (p instanceof PreguntaNoOrdenadaUnica pu) {
                return new RespostaNoOrdenadaUnica(valor, pu, null);
            }

            if (p instanceof PreguntaNoOrdenadaMultiple pm) {
                Set<String> conjunt = new HashSet<>(Arrays.asList(valor.split("&")));
                return new RespostaNoOrdenadaMultiple(conjunt, pm, null);
            }
        } catch (Exception e) {
            throw new IOException("Error construint la resposta des de string.", e);
        }
        throw  new IOException("Tipus de pregunta desconegut.");
    }

    public Usuari dtoToUsuari(UsuariDTO udto) {
        return new Usuari(udto.getUsername(), udto.getPassword());
    }

    public EnquestaDTO enquestaToDTO(Enquesta e) {
        return new EnquestaDTO(e.getId(), e.getNom(), e.getDesc(), dtoconverter.preguntesToDTOs(e.getPreguntes()));
    }
}
