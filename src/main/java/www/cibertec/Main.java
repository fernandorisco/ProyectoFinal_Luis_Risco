package www.cibertec;

public class Main {

    static void main() {

        // Programa para guardar datos de un usuario
        calcularCompraTienda();

    }

    static void calcularCompraTienda(){
        // Declaración de variables
        double precio, importeCompra, importeDescuento, importePagar;
        int cantidad;
        String obsequio;

        // Entrada de datos
        precio = 25.0;
        cantidad = 12;

        // Proceso de calculo
        importeCompra = precio * cantidad;

        if(cantidad > 10) {
            importeDescuento = importeCompra * 0.15;
        } else {
            importeDescuento = importeCompra * 0.05;
        }

        importePagar = importeCompra - importeDescuento;

        if(importePagar > 200) {
            obsequio = "Agenda";
        } else {
            obsequio = "Cuaderno";
        }

        // Salida de resultados
        System.out.println(" SALIDA DE RESULTADOS \n");
        System.out.println(" Precio del Producto: S/. " + precio);
        System.out.println(" Cantidad Comprada \t: S/. " + cantidad);
        System.out.println(" Importe Compra \t: S/. " + importeCompra);
        System.out.println(" Importe Descuento \t: S/. " + importeDescuento);
        System.out.println(" Importe Pagar \t\t: S/. " + importePagar);
        System.out.println(" Obsequio \t\t\t: " + obsequio);


    }
}
