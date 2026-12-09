// TODO 4 (Hook practico): Guardar el PedidoHook en registrarHook() y dispararlo automaticamente en procesar().
public class ProcesadorConHook {
    @SuppressWarnings("unused")
    private PedidoHook hook;

    public void registrarHook(PedidoHook hook) {
        // Pendiente guardar hook
    }

    public void procesar(String codigoPedido, String resumenConfirmacion) {
        System.out.println(resumenConfirmacion);
        System.out.println("  Hook pendiente (TODO 4) para " + codigoPedido);
    }
}
