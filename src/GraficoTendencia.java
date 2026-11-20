public class GraficoTendencia implements ObservadorDivisa{
    @Override
    public void actualizar(CotizacionDivisa cotizacion){
        String direccion = cotizacion.getVariacionPorcentual() >= 0 ? "SUBE" : "BAJA";
        System.out.printf("Gráfico de Tendencia: %s - $%.2f (%s)%n",
                cotizacion.getDivisa(), cotizacion.getValorActual(), direccion);
    }
}