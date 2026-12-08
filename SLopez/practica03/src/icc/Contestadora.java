package icc;
import java.util.Scanner;

/**
 * Objetivo: Es el simular una contestadora telefonica usando un arreglo de objetos Mensaje.
 *
 * @author Santiago Lopez Paulino
 */

public class Contestadora {

    /** Arreglo con las casillas de mensajes de la contestadora. */
    private Mensaje[] mensajes;

    /** Guarda el turno en que llego cada mensaje para ubicar el mas reciente. */
    private int[] ordenLlegada;

    /** Contador acumulado de mensajes agregados para asignar su turno. */
    private int turnoActual;

    /**
     * Crea una contestadora con espacio para 10 mensajes.
     */

    public Contestadora() {
        this(10);
    }

    /**
     * Crea una contestadora con la capacidad indicada.
     *
     * @param capacidad es la cantidad maxima de mensajes a guardar
     */
    public Contestadora(int capacidad) {
        this.mensajes = new Mensaje[capacidad];
        this.ordenLlegada = new int[capacidad];
        this.turnoActual = 0;
    }

    /**
     * Devuelve el arreglo de mensajes.
     *
     * @return es el arreglo de mensajes
     */
    public Mensaje[] obtenerMensajes() {
        return mensajes;
    }

    /**
     * Asigna un nuevo arreglo de mensajes.
     *
     * @param mensajes es el arreglo de mensajes a establecer
     */
    public void asignarMensajes(Mensaje[] mensajes) {
        this.mensajes = mensajes;
        this.ordenLlegada = new int[mensajes.length];
        this.turnoActual = 0;
    }

    /**
     * Guarda un mensaje en la primera casilla vacia o ya escuchada.
     * Si todas las casillas estan ocupadas por mensajes sin escuchar, avisa en pantalla.
     *
     * @param mensaje el mensaje que se quiere guardar
     */
    public void agregarMensaje(Mensaje mensaje) {
        int i = 0;
        boolean guardado = false;

        while (i < mensajes.length && !guardado) {
            if (mensajes[i] == null || mensajes[i].fueEscuchado()) {
                mensajes[i] = mensaje;
                turnoActual++;
                ordenLlegada[i] = turnoActual;
                guardado = true;
            }
            i++;
        }

        if (!guardado) {
            System.out.println("La Contestadora está llena!");
        }
    }

    /**
     * Muestra el mensaje no escuchado mas reciente y lo marca como escuchado.
     */
    public void escucharMensaje() {
        int indiceMasReciente = -1;
        int mayorTurno = -1;

        for (int i = 0; i < mensajes.length; i++) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                if (ordenLlegada[i] > mayorTurno) {
                    mayorTurno = ordenLlegada[i];
                    indiceMasReciente = i;
                }
            }
        }

        if (indiceMasReciente != -1) {
            System.out.println(mensajes[indiceMasReciente].escuchar());
        } else {
            System.out.println("No hay Mensajes");
        }
    }

    /**
     * Muestra todos los mensajes pendientes por escuchar, los marca como escuchados
     * e imprime cuantos se escucharon o si no hay mensajes.
     */
    public void escucharMensajes() {
        int escuchadosAhora = 0;

        for (int i = 0; i < mensajes.length; i++) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                escuchadosAhora++;
                System.out.println("Mensaje " + escuchadosAhora + ": " + mensajes[i].escuchar());
            }
        }

        if (escuchadosAhora > 0) {
            System.out.println(escuchadosAhora + " mensaje(s) escuchados");
        } else {
            System.out.println("No hay mensajes");
        }
    }

    /**
     * Ejecuta el menu interactivo de la contestadora.
     *
     * @param args son los argumentos de entrada
     */
    public static void main(String[] args) {
        Contestadora contestadora = new Contestadora();
        Scanner entrada = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 4) {
            System.out.println("Contestadora");
            System.out.println("1. Agregar mensaje");
            System.out.println("2. Revisar mensaje reciente");
            System.out.println("3. Revisar mensajes");
            System.out.println("4. Salir");
            System.out.print("Seleccione la opcion --> ");
            opcion = entrada.nextInt();
            entrada.nextLine();

            if (opcion == 1) {
                System.out.print("Introduce Mensaje --> ");
                String texto = entrada.nextLine();
                contestadora.agregarMensaje(new Mensaje(texto));
            } else if (opcion == 2) {
                contestadora.escucharMensaje();
            } else if (opcion == 3) {
                contestadora.escucharMensajes();
            }
        }
    }
}
