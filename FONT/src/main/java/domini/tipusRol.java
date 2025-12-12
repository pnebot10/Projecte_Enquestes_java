package domini;
/**
 * Enumeració que representa els diferents rols que pot tenir un usuari dins una enquesta.
 * Els valors disponibles són:
 *   CREADOR: Usuari que ha creat l'enquesta i té permisos de gestió.
 *   RESPONENT: Usuari convidat a respondre les preguntes de l'enquesta.
 *   MODIFICADOR: Usuari amb permisos per modificar l'enquesta i les seves preguntes.
 * Aquesta enumeració permet controlar les accions permeses i els drets de cada usuari en el sistema d'enquestes.

 */
public enum tipusRol {
    /**
     * Rol de creador de l'enquesta.
     * <p>
     * Té control total sobre l'enquesta: pot crear-la, modificar-la,
     * eliminar-la i gestionar els rols dels altres usuaris.
     */
    CREADOR,
    /**
     * Rol de respondent de l'enquesta.
     * <p>
     * Pot visualitzar l'enquesta i respondre les seves preguntes,
     * però no pot modificar-ne el contingut.
     */
    RESPONENT,
    /**
     * Rol de modificador de l'enquesta.
     * <p>
     * Pot modificar el contingut de l'enquesta (preguntes, títol,
     * descripció, etc.), però no pot eliminar-la ni gestionar rols.
     */
    MODIFICADOR,
}
