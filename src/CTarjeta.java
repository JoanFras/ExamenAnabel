/**
 * @author Joan
 * @version 1.0
 */


public class CTarjeta {
    /**
     * @param argumento args args
     */
    double saldo = 0;
    public static void main(String[] args) {
        CTarjeta miTarjeta = new CTarjeta();
        System.out.println("Saldo inicial: " + miTarjeta.saldo);
        miTarjeta.recargar(-50);
        miTarjeta.recargar(100);
        miTarjeta.recargar(200);
        miTarjeta.recargar(300);
        System.out.println("Saldo tras recargas: " + miTarjeta.saldo);
        miTarjeta.pagar(0);
        System.out.println("Saldo final: " + miTarjeta.saldo);
    }

    /**
     *
     * @param cantidad
     * @return código
     */
    public int recargar(double cantidad) {
        int codigo;
        if (cantidad < 0) {
            System.out.println("No se puede recargar una cantidad negativa");
            codigo = 1;
        } else if (cantidad == -5) {
            System.out.println("Error especial para pruebas");
            codigo = 2;
        } else {
            saldo = saldo + cantidad; // ← ERROR INTENCIONAL
            codigo = 0;
        }
        return codigo;
    }

    /**
     *
     * @param cantidad cantidad
     */
    public void pagar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("No se puede pagar una cantidad negativa");
        } else if (cantidad > saldo) {
            System.out.println("Saldo insuficiente");
        } else {

        }
    }
}