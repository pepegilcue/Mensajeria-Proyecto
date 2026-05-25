import java.util.GregorianCalendar;

/**
 * @author Javier Oliveros Lepe y Jose Gil Cue
 */
public class Mensaje {
    // Atributos privados para guardar los datos
    private static final String APIPA = "169.254.0.1";
    private String usuario;
    private GregorianCalendar fecha;
    private String ip;
    private String texto;
    
    // Constructor para cuando no nos pasan datos y creamos el mensaje pordefecto
    public Mensaje(){
        this.usuario = "System";
        this.fecha = new GregorianCalendar();
        this.ip = Mensaje.APIPA;
        this.texto = encripta("Por defecto"); 
    }
    //Constructor para crear mensaje
    public Mensaje(String usuario, String ip, String texto){
        this.usuario = usuario;
        this.fecha = new GregorianCalendar();
        if(esValida(ip)){
            this.ip = ip;
        } else {
            this.ip = Mensaje.APIPA;
        }
        this.texto = encripta(texto);
    }

    // Getters
    public String getUsuario() {
        return usuario;
    }
    //Metodo pa sacar la fecha
    public String getFecha() {
        //Entorno:
        byte dia, mes;
        short anio;      
        
        //Algoritmo para sacar los datos del calendario y ponerlo con formato
        dia = (byte) fecha.get(GregorianCalendar.DAY_OF_MONTH);
        mes = (byte) (fecha.get(GregorianCalendar.MONTH) + 1);
        anio = (short) fecha.get(GregorianCalendar.YEAR);
        return String.format("%02d/%02d/%04d", dia, mes, anio);
    }
    public String getIp() {
        return ip;
    }
    
    //devuelve el texto ya desencriptado¡
    public String getTexto() {
        return desencripta(this.texto);
    }
    
    // expresión regular para los 4 octetos de la IP 1-254
    private static boolean esValida(String ip){
        //Entorno:
        String regex;
        
        //Algoritmo:
        regex = "^((25[0-4]|2[0-4][0-9]|1[0-9][0-9]|[1-9][0-9]|[1-9])\\.){3}(25[0-4]|2[0-4][0-9]|1[0-9][0-9]|[1-9][0-9]|[1-9])$";
        return ip != null && ip.matches(regex);
    }
    //función para darle la vuelta a las letras de cada palabra por separado
    public static String reverse(String cad) {
        //Entorno:
        int i;
        String[] palabras;
        String resultado;
        StringBuilder palabraInvertida;
        
        //Algoritmo Cortamos el texto por los espacios para pillar cada palabra
        if (cad == null) return "";
        palabras = cad.split(" ", -1); 
        resultado = "";
        
        //for para girar las letras y pegarlas con un espacio en medio
        for (i = 0; i < palabras.length; i++) {
            palabraInvertida = new StringBuilder(palabras[i]);
            resultado += palabraInvertida.reverse().toString();
            if (i < palabras.length - 1) {
                resultado += " ";
            }
        }
        return resultado;
    }//Fin Funcion   
    
    // Metodo principal para liar el texto pasandolo a mayusculas girandolo y metiendo Cesar
    private static String encripta(String msg) {
        // Entorno:
        int i;
        String cifrado;
        char car;
        final int clave = 3;
        //Algoritmo
        if (msg == null) return "";
        cifrado = "";
        msg = msg.toUpperCase(); 
        msg = reverse(msg);
        //Recorremos el texto sumando tres a las letras y controlando no pasarnos de la Z
        for (i = 0; i < msg.length(); i++) {
            car = msg.charAt(i);
            if (Character.isLetter(car)) {
                car = (char) (car + clave);
                if (car > 'Z') {
                    car = (char) ('A' + (car - 'Z' - 1));
                }
            }
            cifrado += car;
        }
        return cifrado;
    }//Fin Funcion
    //Hace lo contrtario al cesar, va restando 3 y volviendo a girar las palabras
    private static String desencripta(String msg) {
        // Entorno:
        int i;
        String descifrado;
        char car;
        final int clave = 3;

        // Algoritmo:
        if (msg == null) return "";
        descifrado = "";
// Restamos tres a cada letra y si baja de la A le damos la vuelta por el final
        for (i = 0; i < msg.length(); i++) {
            car = msg.charAt(i);
            if (Character.isLetter(car)) {
                car = (char) (car - clave);
                if (car < 'A') {
                    car = (char) ('Z' - ('A' - car - 1));
                }
            }
            descifrado += car;
        }
        
        return reverse(descifrado);
    }//Fin Funcion
}