
import java.net.DatagramPacket;
import java.net.DatagramSocket;
public class Servidor {
    private ModeloServidor modelo = new ModeloServidor();

    public void iniciar(int puerto) throws Exception {
        DatagramSocket socket = new DatagramSocket(puerto);
        System.out.println("Servidor iniciado" + puerto);
        while (true) {
            byte[] bufferE = new byte[1024];
            DatagramPacket entrada = new DatagramPacket(bufferE, bufferE.length);
            socket.receive(entrada);

            String recibido = new String(entrada.getData(), 0, entrada.getLength());
            System.out.println("Recibido: " + recibido);
            String respuesta = "";
            String[] partes = recibido.trim().split(",");
            try {
                switch (partes[0]) {
                    case "Registrarse":
                        if(partes.length <5) {
                            respuesta = "Datos incompletos ";
                            break;
                        }
                        Usuario usuario = new Usuario(
                                partes[1],
                                partes[2],
                                partes[3],
                                partes[4]);
                        modelo.agregarUsuario(usuario);
                        respuesta = "Usuario registrado: ";
                        break;
                    case "Buscar":
                        if (partes.length < 2) {
                            respuesta = "Falta la cedula";
                            break;
                        }
                        Usuario usuarioB = modelo.buscarUsuario(partes[1]);
                        if (usuarioB != null) {
                            respuesta = usuarioB.toString();
                        } else{
                            respuesta = "Usuario no encontrado";
                        }
                        break;
                    case "Asignar":
                        boolean asignado = modelo.asignarTarjeta(partes[1]);
                        respuesta = asignado ? "Tarjeta asignado: " : "error";
                        break;
                    case "Saldo":
                        double monto = Double.parseDouble(partes[2]);
                        boolean cargado = modelo.cargarSaldo(partes[1], monto);
                        respuesta = cargado ? "Saldo cargado: " + monto : "Error al cargar saldo";
                        break;
                    default:
                        respuesta = "No existe";

                }

                }
                catch(Exception e){
                respuesta = "Error: ";

            }
            byte[] salida = respuesta.getBytes();
            DatagramPacket salidaP = new DatagramPacket(salida, salida.length, entrada.getAddress(), entrada.getPort());
            socket.send(salidaP);
        }

    }
}
