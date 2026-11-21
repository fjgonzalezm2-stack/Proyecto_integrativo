/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebajuego;
public enum TipoSprite {
    EN_COMUN("/sprites/En_Comun.png"),
    EN_JEFE("/sprites/En_Jefe.png"),
    EN_KAMIKASE("/sprites/En_Kamikase.png"),
    EN_TIRADOR("/sprites/En_Tirador.png"),
    JUGADOR("/sprites/Jugador.png"),
    JUGADOR_ESCUDO("/sprites/Jugador_Escudo.png");
    
    private final String resourcePath;

    TipoSprite(String resourcePath) {
        this.resourcePath = resourcePath;
    }

    public String getResourcePath() {
        return resourcePath;
    }
}