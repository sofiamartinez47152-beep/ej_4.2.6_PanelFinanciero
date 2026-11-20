public class AlarmaLimite implements ObservadorDivisa {
    private String divisaObjetivo;
    private double limiteMaximo;
    public AlarmaLimite(String divisaObjetivo, double limiteMaximo){
        this.divisaObjetivo = divisaObjetivo;
        this.limiteMaximo = limiteMaximo;
    }
    @Override
    public void actualizar(CotizacionDivisa cotizacion){
        //Solo suena la alarma si es la divisa configurada y superó el tope
        if(cotizacion.getDivisa().equalsIgnoreCase(divisaObjetivo) && cotizacion.getValorActual() >= limiteMaximo){
            System.out.printf("ALARMA LÍMITE: %s alcanzó $%.2f (superó el tope de $%.2f)%n", cotizacion.getDivisa(), cotizacion.getValorActual(), limiteMaximo);
        }
    }
}