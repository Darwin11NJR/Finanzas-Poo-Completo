public class Gasto extends Transaccion {
    public Gasto(double m) { super(m); }
    public double getValor() { return -monto; }
}