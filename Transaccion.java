public abstract class Transaccion {
    protected double monto;
    public Transaccion(double m) { this.monto = m; }
    public abstract double getValor();
}