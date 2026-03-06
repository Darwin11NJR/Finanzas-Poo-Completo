import java.util.*;
public class Libro {
    List<Transaccion> lista = new ArrayList<>();
    public void add(Transaccion t) { lista.add(t); }
    public double total() { return lista.stream().mapToDouble(t->t.getValor()).sum(); }
}