package dto;

import domini.*;

import java.io.IOException;
import java.util.*;

/**
 * Classe singleton que proporciona mètodes per convertir entre entitats del domini i els seus corresponents DTOs.
 * Permet la conversió de Plantilla a EnquestaDTO, Pregunta a PreguntaDTO, Enquesta a EnquestaDTO,
 * així com la construcció d'entitats del domini a partir dels DTOs.
 */
public class DTOconverter {
    /** Instància singleton de la classe DTOconverter. */
    private static DTOconverter dtoconverter;
    /** Constructor privat per evitar la instanciació externa. */
    private DTOconverter() {}
    /** Mètode estàtic per obtenir l'instància singleton de DTOconverter.
     * @return la instància del DTOconverter.
     * */
    public static DTOconverter getInstance() {
        if (dtoconverter == null) dtoconverter = new DTOconverter();
        return dtoconverter;
    }
    /**
     * Mètode per convertir una Plantilla a un EnquestaDTO.
     * @param p Plantilla a convertir.
     * @return EnquestaDTO corresponent.
     */
    public EnquestaDTO plantillaToDTOEnquesta(Plantilla p) {
        return new EnquestaDTO(p.getIdPlantilla(), p.getNomPlantilla(), null, preguntesToDTOs(p.getPreguntes()));
    }
    /**
     * Mètode per convertir una llista de Pregunta a una llista de PreguntaDTO.
     * @param preguntas Llista de preguntes a convertir.
     * @return Llista de PreguntaDTO corresponent.
     * */
    public ArrayList<PreguntaDTO> preguntesToDTOs(ArrayList<Pregunta> preguntas) {
        ArrayList<PreguntaDTO> preguntaDTO = new ArrayList<>();
        for (Pregunta p : preguntas) {
            preguntaDTO.add(preguntaToDTO(p));
        }
        return preguntaDTO;
    }

    /**
     * Mètode per convertir una Pregunta a un PreguntaDTO.
     * @param p Pregunta a convertir.
     * @return PreguntaDTO corresponent.
     */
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
    /**
     * Mètode per convertir els atributs bàsics d'una Enquesta a un EnquestaDTO.
     * @param e Enquesta a convertir.
     * @return EnquestaDTO amb els atributs bàsics (id, nom i desc).
     */
    public EnquestaDTO atributsEnquestaToDTO(Enquesta e) {
        return new EnquestaDTO(e.getId(), e.getNom(), e.getDesc());
    }
    /**
     * Mètode per convertir un EnquestaDTO a una Enquesta buida (sense preguntes).
     * @param edto EnquestaDTO a convertir.
     * @return Enquesta buida amb els atributs corresponents.
     */
    public Enquesta dtoToEnquestaBuida(EnquestaDTO edto) {
        return new Enquesta(edto.getId(), edto.getNom(), edto.getDesc());
    }

    /**
     * Mètode per construir una Pregunta a partir d'un PreguntaDTO.
     * @param dto PreguntaDTO a convertir.
     * @return Pregunta corresponent.
     * @throws IOException Si el tipus de pregunta és desconegut.
     */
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

    /**
     * Mètode per convertir una Resposta a un RespostaDTO.
     * @param r Resposta a convertir.
     * @param username Nom d'usuari associat a la resposta.
     * @param idPregunta Identificador de la pregunta associada a la resposta.
     * @return RespostaDTO corresponent.
     */
    public RespostaDTO respostaToDTO(Resposta<?> r, String username, int idPregunta) {
        String tipusResposta = r.getClass().getSimpleName().replace("Resposta", "").toUpperCase();
        return new RespostaDTO(idPregunta, tipusResposta , r.answerToString(), username);
    }

    /**
     * Mètode per construir una Resposta a partir d'un RespostaDTO i una Pregunta.
     * @param rdto RespostaDTO a convertir.
     * @param p Pregunta associada a la resposta.
     * @return Resposta corresponent.
     * @throws IOException Si hi ha un error en la construcció de la resposta.
     */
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

    /**
     * Mètode per convertir un UsuariDTO a un Usuari.
     * @param udto UsuariDTO a convertir.
     * @return Usuari corresponent.
     */
    public Usuari dtoToUsuari(UsuariDTO udto) {
        return new Usuari(udto.getUsername(), udto.getPassword());
    }

    /**
     * Mètode per convertir una Enquesta a un EnquestaDTO.
     * @param e Enquesta a convertir.
     * @return EnquestaDTO corresponent amb id, nom, desc, i preguntes.
     */
    public EnquestaDTO enquestaToDTO(Enquesta e) {
        return new EnquestaDTO(e.getId(), e.getNom(), e.getDesc(), dtoconverter.preguntesToDTOs(e.getPreguntes()));
    }

    /** Construeix una PlantillaDTO a partir d'una Plantilla
     * @param p objecte de la plantilla que es vol passar a PlantillaDTO
     * @return PlantillaDTO
     */
    public PlantillaDTO plantillaToDTO(Plantilla p) {
        List<PreguntaDTO> preguntesDTO = new ArrayList<>();
        if (p.getPreguntes() != null) {
            for (Pregunta preg : p.getPreguntes()) {
                preguntesDTO.add(preguntaToDTO(preg));
            }
        }
        return new PlantillaDTO(p.getIdPlantilla(), p.getNomPlantilla(), p.getDescripcioPlantilla(), preguntesDTO);
    }

    /** Construeix una Plantilla de domini a partir d'una PlantillaDTO.
     * @param dto Plantilla que es vol passar a PlantillaDTO
     * @return Plantilla
     */
    public Plantilla construirPlantillaDesdeDTO(PlantillaDTO dto) {
        ArrayList<Pregunta> preguntesDomini = new ArrayList<>();
        try {
            if (dto.getPreguntes() != null) {
                for (PreguntaDTO pDto : dto.getPreguntes()) {
                    Pregunta p = construirPreguntaDesdeDTO(pDto);
                    preguntesDomini.add(p);
                }
            }
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return new Plantilla(dto.getId(), preguntesDomini, dto.getNom(), dto.getDescripcio());
    }

    /** Converteix una llista de Plantilla de domini a llista de PlantillaDTO.
     * @param plantillesDomini llista de plantilla domini que es vol passar a PlantillaDTO.
     * @return ArrayList de PlantillaDTO
     */
    public ArrayList<PlantillaDTO> plantillesToDTO(List<Plantilla> plantillesDomini) {
        ArrayList<PlantillaDTO> result = new ArrayList<>();
        if (plantillesDomini == null) return result;

        for (Plantilla p : plantillesDomini) {
            result.add(plantillaToDTO(p));
        }
        return result;
    }

    /** Converteix una llista de PlantillaDTO a llista de Plantilla de domini.
     * @param plantillesDTO llista de PlantillaDTO que es vol passar a llista de Plantilla de domini
     * @return ArrayList de Plantilla
     */
    public ArrayList<Plantilla> plantillesFromDTO(List<PlantillaDTO> plantillesDTO) {
        ArrayList<Plantilla> result = new ArrayList<>();
        if (plantillesDTO == null) return result;

        for (PlantillaDTO dto : plantillesDTO) {
            result.add(construirPlantillaDesdeDTO(dto));
        }
        return result;
    }

}
