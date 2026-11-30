/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juego.pruebajuego;
/**
 * Enumeración que define los tipos de sprites y sus rutas de recursos.
 */
public enum TipoSprite {
    EN_COMUN("/sprites/En_Comun.png"),
    EN_JEFE("/sprites/En_Jefe.png"),
    EN_KAMIKASE("/sprites/En_Kamikase.png"),
    EN_TIRADOR("/sprites/En_Tirador.png"),
    JUGADOR("/sprites/Jugador.png"),
    JUGADOR_ESCUDO("/sprites/Jugador_Escudo.png");
    private final String resourcePath;
    /**
     * Asocia una ruta de recurso a cada tipo de sprite.
     *
     * @param resourcePath ruta de la imagen.
     */
    TipoSprite(String resourcePath) {
        this.resourcePath = resourcePath;
    }
    /**
     * Obtiene la ruta del sprite.
     *
     * @return ruta del recurso.
     */
    public String getResourcePath() {
        return resourcePath;
    }
}