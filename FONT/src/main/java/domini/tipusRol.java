package domini;
/**
 * Enumeració que representa els diferents rols que pot tenir un usuari dins una enquesta.
 * <p>
 * Els valors disponibles són:
 * <ul>
 *   <li><b>CREADOR</b>: Usuari que ha creat l'enquesta i té permisos de gestió.</li>
 *   <li><b>RESPONENT</b>: Usuari convidat a respondre les preguntes de l'enquesta.</li>
 * </ul>
 * Aquesta enumeració permet controlar les accions permeses i els drets de cada usuari en el sistema d'enquestes.
 * </p>

 */
public enum tipusRol {
    CREADOR,
    RESPONENT,
}
