public class EnvioTerrestre implements MetodoEnvio {
    @Override
    public double calcularTarifa(double pesoKg) {
        return 2.50 + (pesoKg * 0.50);
    }

    @Override
    public String getNombre() {
        return "Terrestre";
    }
}
