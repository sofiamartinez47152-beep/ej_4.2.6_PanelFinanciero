//Estructura para pasar los datos de la divisa a los paneles
public class CotizacionDivisa{
    private final String divisa;
    private final double valorActual;
    private final double variacionPorcentual;

    public CotizacionDivisa(String divisa, double valorActual, double variacionPorcentual){
        this.divisa = divisa;
        this.valorActual = valorActual;
        this.variacionPorcentual = variacionPorcentual;
    }
    public String getDivisa(){
        return divisa;
    }
    public double getValorActual(){
        return valorActual;
    }
    public double getVariacionPorcentual(){
        return variacionPorcentual;
    }
}