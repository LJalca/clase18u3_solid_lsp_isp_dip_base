// ARCHIVO DE REFERENCIA PARA ANALISIS (TA): NO SE EDITA EN LA PRACTICA.
// Observa las 3 fallas de diseno antes de aplicar LSP, ISP y DIP.
public class ServicioMonolitico {

    // Falla ISP: obliga a implementar metodos que un canal simple no usa.
    public interface MensajeroGigante {
        void enviarEmail(String texto);
        void enviarSms(String texto);
        void imprimirTicket();
    }

    // Falla DIP: crea directamente una dependencia rigida con "new".
    private final MensajeroGigante mensajero = new MensajeroGigante() {
        @Override public void enviarEmail(String texto) { System.out.println(texto); }
        @Override public void enviarSms(String texto) { }
        @Override public void imprimirTicket() { }
    };

    // Falla LSP: rompe el contrato lanzando excepcion inesperada para un tipo de envio valido.
    public double calcularTarifa(String tipoEnvio, double pesoKg) {
        if ("RETIRO_TIENDA".equals(tipoEnvio)) {
            throw new UnsupportedOperationException("No aplica tarifa");
        }
        return 2.50 + pesoKg * 0.50;
    }

    public void avisar(String mensaje) {
        mensajero.enviarEmail(mensaje);
    }
}
