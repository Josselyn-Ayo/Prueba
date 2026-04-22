public class Tarjeta {
    private Usuario usuario;
    private double saldo;

    public void asignarTarjeta(Usuario usuario) {
        this.usuario = usuario;
        this.saldo = 0;
    }
    public void cargarSaldo(double monto) {
        this.saldo += monto;
    }
    public boolean pagarPasaje(double saldo) {
        if(saldo >= 0.40){
            saldo = saldo - 0.40;
            return true;
        }
        return false;
    }

    public double getSaldo() {
        return saldo;
    }

}
