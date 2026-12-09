public class Main {
    public static void main(String[] args) {
        MetodoEnvio terrestre = new EnvioTerrestre();
        MetodoEnvio retiro = new EnvioRetiroTienda();

        GestorPedidos gestorCorreo = new GestorPedidos(new NotificadorEmail());
        GestorPedidos gestorSms = new GestorPedidos(new NotificadorSms());

        ProcesadorConHook procesador = new ProcesadorConHook();
        procesador.registrarHook(codigo -> System.out.println("  [Hook] Auditoria registrada para " + codigo));

        String res1 = gestorCorreo.confirmar("PED-101", terrestre, 4.0);
        procesador.procesar("PED-101", res1);

        String res2 = gestorSms.confirmar("PED-102", retiro, 4.0);
        procesador.procesar("PED-102", res2);
    }
}
