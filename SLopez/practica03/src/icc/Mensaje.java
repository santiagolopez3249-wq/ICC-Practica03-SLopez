package icc;

/**
 * Objetivo: Es el que Guarde un mensaje de contestadora junto con su estado de lectura.
 *
 * @author Santiago Lopez Paulino
 */

public class Mensaje {

    /** Texto del mensaje recibido. */
    private String contenido;

    /** Vale true cuando el mensaje ya se escucho y false mientras sigue pendiente del mensaje. */
    private boolean escuchado;

    /**
     * Crea un mensaje vacio sin marcar como escuchado.
     */
    public Mensaje() {
        this.contenido = "";
        this.escuchado = false;
    }

    /**
     * Crea un mensaje con el texto dado y lo deja pendiente por escuchar.
     *
     * @param contenido es eltexto del mensaje
     */
    public Mensaje(String contenido) {
        this.contenido = contenido;
        this.escuchado = false;
    }

    /**
     * Crea un mensaje indicando tanto su texto como si ya fue escuchado.
     *
     * @param contenido el texto del mensaje
     * @param escuchado es el estado inicial de escuchado
     */
    public Mensaje(String contenido, boolean escuchado) {
        this.contenido = contenido;
        this.escuchado = escuchado;
    }

    /**
     * Devuelve el texto actual del mensaje.
     *
     * @return contenido del mensaje
     */
    public String obtenerContenido() {
        return contenido;
    }

    /**
     * Indica si el mensaje ya fue escuchado.
     *
     * @return true si ya se escucho, false si sigue sin escuchar
     */
    public boolean obtenerEscuchado() {
        return escuchado;
    }

    /**
     * Cambia el texto del mensaje.
     *
     * @param contenido es el nuevo texto del mensaje
     */
    public void asignarContenido(String contenido) {
        this.contenido = contenido;
    }

    /**
     * Cambia el estado de escuchado del mensaje.
     *
     * @param escuchado nuevo valor de escuchado
     */
    public void asignarEscuchado(boolean escuchado) {
        this.escuchado = escuchado;
    }

    /**
     * Regresa el contenido del mensaje y lo marca como escuchado.
     *
     * @return texto del mensaje
     */
    public String escuchar() {
        this.escuchado = true;
        return this.contenido;
    }

    /**
     * Revisa si el mensaje ya fue escuchado.
     *
     * @return true si ya se escucho, false en caso contrario
     */
    public boolean fueEscuchado() {
        return this.escuchado;
    }
}
