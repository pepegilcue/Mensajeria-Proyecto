/**
 *
 * @author Javier Oliveros Lepe- Jose Gil Cue
 */
public class Mensajeria {
    // Funcion para leer del teclado sin que reviente el programa si meten letras
    public static byte LeerByte(){
        //Entorno:
        short n;
        boolean error;
        
        //Algoritmo:
        error = true;
        n = 0; 
        
        // El bucle se repite hasta que el usuario meta un numero que este en rango
        while (error){
            try {
                n = Leer.datoShort();
                if (n < -128 || n > 127){
                    System.out.print("Ese dato no es válido. Teclee otro: ");
                } else {
                    error = false; // El dato es numérico y está en el rango correcto
                }
            } catch (Exception e) {
               // Si salta una excepcion por meter texto avisamos y pedimos otra vez
                System.out.print("Error: Debe introducir un número entero. Inténtelo de nuevo: ");
            }
        }//Fin Mientras
        
        return (byte) n;
    }//Fin Función
    
// El main que arranca toda la aplicacion con el menu interactivo
    public static void main(String[] args) {
        //Entorno:
        Cola colaMensajes;
        Mensaje mensajeRecibido;
        byte opcion;
        String usuario, ip, texto;
        char respuesta;
                
        
        //Algoritmo:
        colaMensajes = new Cola();
        
        // Pintamos el menu en pantalla continuamente hasta que elijan salir
        do{
            System.out.println("1. Envío instantáneo");
            System.out.println("2. Enviar mensaje");
            System.out.println("3. Recibir mensaje");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = Mensajeria.LeerByte();
            System.out.println("");
            
            // Evaluamos la opcion elegida con un switch clasico
            switch(opcion){
                // Creamos un mensaje rapido por defecto y directo a la cola
                case 1:                  
                    colaMensajes.meterEnCola(new Mensaje());
                    System.out.println("Mensaje instantáneo enviado");
                break;
                    
                case 2:
                    // Pedimos todos los campos por consola usando la clase Leer
                    System.out.print("Introducir su nombre de usuario: ");
                    usuario = Leer.dato();                    
                    System.out.print("Introducir la dirección IP: ");
                    ip = Leer.dato();                    
                    System.out.print("Introducir el mensaje: ");
                    texto = Leer.dato();
                    // Construimos el objeto y el se encarga de encriptar e insertar                    
                    colaMensajes.meterEnCola(new Mensaje(usuario, ip, texto));
                    System.out.println("Mensaje enviado correctamente");
                    System.out.println("");
                break;
                    
                case 3:
                   // Si no hay mensajes avisamos y si los hay los mostramos legibles
                    if (colaMensajes.esColaVacia()) {
                        System.out.println("No hay más mensajes");
                    } else {
                        mensajeRecibido = (Mensaje) colaMensajes.sacarDeCola();
                        System.out.println("Usuario: " + mensajeRecibido.getUsuario());
                        System.out.println("Fecha: " + mensajeRecibido.getFecha());
                        System.out.println("IP: " + mensajeRecibido.getIp());
                        System.out.println("Texto: " + mensajeRecibido.getTexto());
                        System.out.println("");
                    }
                break;
                    
                case 4:
                    // Si quedan cosas en la cola preguntamos antes de cerrar por si acaso
                    if (!colaMensajes.esColaVacia()) {
                        System.out.print("Hay mensajes pendientes de recibir. ¿Salir de todas formas? (S/N): ");
                        respuesta = Leer.datoChar();
                        if (Character.toUpperCase(respuesta) != 'S') {
                            opcion = 0;
                        }
                    }
                break;                
            }
        }while(opcion != 4);        
    }
}