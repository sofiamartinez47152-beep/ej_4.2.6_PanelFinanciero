public class TablaConversion implements ObservadorDivisa{
    @Override
    public void actualizar(CotizacionDivisa cotizacion){
        //Muestra una conversión rápida de 100 unidades con el nuevo valor
        double totalCien = cotizacion.getValorActual() * 100;
        System.out.printf("Tabla Conversión: 1 %s = $%.2f | 100 %s = $%.2f%n", cotizacion.getDivisa(), cotizacion.getValorActual(), cotizacion.getDivisa(), totalCien);
    }
}