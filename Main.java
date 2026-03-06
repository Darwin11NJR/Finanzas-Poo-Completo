public class Main {
    public static void main(String[] args) {
        Libro miLibro = new Libro();
        miLibro.add(new Ingreso(1000));
        miLibro.add(new Gasto(200));
        System.out.println("Saldo: " + miLibro.total());
    }
}