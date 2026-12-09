import java.util.Locale;

// TODO 3 (DIP): Recibir CanalNotificacion por constructor (inyeccion de dependencia) y usarlo en confirmar().
public class GestorPedidos {
    @SuppressWarnings("unused")
    private final CanalNotificacion canal;

    public GestorPedidos(CanalNotificacion canal) {
        this.canal = canal;
    }

    public String confirmar(String codigoPedido, MetodoEnvio envio, double pesoKg) {
        double tarifa = envio.calcularTarifa(pesoKg);
        return "PENDIENTE_DIP | " + codigoPedido + " | $" + String.format(Locale.US, "%.2f", tarifa);
    }
}
