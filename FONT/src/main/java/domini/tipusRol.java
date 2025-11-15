package domini;
/**
 * Enumeració que representa els diferents rols que pot tenir un usuari dins una enquesta.
 * Els valors disponibles són:
 *   CREADOR: Usuari que ha creat l'enquesta i té permisos de gestió.
 *   RESPONENT: Usuari convidat a respondre les preguntes de l'enquesta.
 * Aquesta enumeració permet controlar les accions permeses i els drets de cada usuari en el sistema d'enquestes.

 */
public enum tipusRol {
    CREADOR,
    RESPONENT,
    MODIFICADOR,
}
