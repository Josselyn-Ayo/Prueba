import java.util.ArrayList;

public class ModeloServidor {
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }
    public Usuario buscarUsuario(String usuario) {
        for (Usuario us : usuarios) {
            if (us.getNombre().equals(usuario)) {
                return us;
            }
        }
        return null;
    }
    public boolean asignarTarjeta(String cedula) {
        Usuario u = buscarUsuario(cedula);
        if (u != null) {
            u.setTarjeta(new Tarjeta());
            return true;
        }
        return false;
    }
    public boolean cargarSaldo(String cedula, double monto) {
        Usuario u = buscarUsuario(cedula);
        if (u != null && u.getTarjeta() != null) {
            u.getTarjeta().cargarSaldo(monto);
            return true;
        }
        return false;
    }
}
