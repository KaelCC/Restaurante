package App;
import Model.Pedido;

public class Main {
    public static void main(String[] args) {
        Pedido p1 = new Pedido.Builder("Bandeja Paisa")
                .conEntrada("Empanadas")
                .conBebida("Jugo de lulo")
                .conPostre("Tres leches")
                .build();

        // Pedido mínimo
        Pedido p2 = new Pedido.Builder("sancocho")
                .conObservaciones("Sin cilantro")
                .build();
System.out.println(p1);
System.out.println(p2);

        Pedido p3 = new Pedido.Builder(null).conBebida("Agua").build();

    }
}
