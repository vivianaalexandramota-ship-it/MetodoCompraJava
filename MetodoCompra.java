public class MetodoCompra {

        public static double calcularTotal(double precio, int cantidad) {
        double total = precio * cantidad;
        return total;
    }

    public static void main(String[] args) {

        double precio = 20;
        int cantidad = 4;

        double resultado = calcularTotal(precio, cantidad);

        System.out.println("El total de la compra es: " + resultado);

    }

}