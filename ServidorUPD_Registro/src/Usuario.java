public class Usuario {
    private String cedula;
    private String correo;
    private String telefono;
    private String nombre;
    private Tarjeta tarjeta;

    public Usuario(String cedula, String correo, String telefono, String nombre) {
        this.cedula= cedula;
        this.correo= correo;
        this.telefono = telefono;
        this.nombre = nombre;

    }

    public String getCedula() {
        return cedula;
    }

    public void setTarjeta(Tarjeta tarjeta) {
        this.tarjeta = tarjeta;
    }

    public Tarjeta getTarjeta() {
        return tarjeta;
    }

    public String getNombre() {
        return nombre;
    }
    @Override
    public String toString() {
        return nombre + " ," + cedula + " ," + correo + " ," + telefono;
    }
}
