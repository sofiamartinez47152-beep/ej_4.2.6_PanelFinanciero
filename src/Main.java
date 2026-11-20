public class Main {
    public static void main(String[] args){
        MonitorDivisas monitor = new MonitorDivisas();
        //Instancio las herramientas de visualización
        ObservadorDivisa grafico = new GraficoTendencia();
        ObservadorDivisa tabla = new TablaConversion();
        ObservadorDivisa alarmaDolar = new AlarmaLimite("USD", 1200.0);
        //Los suscribo al monitor central
        monitor.suscribir(grafico);
        monitor.suscribir(tabla);
        monitor.suscribir(alarmaDolar);
        //Valores iniciales del dólar y el euro
        monitor.actualizarCotizacion("USD", 1150.0);
        monitor.actualizarCotizacion("EUR", 1250.0);
        //Nuevos ciclos: el dólar supera el límite de 1200 y dispara la alarma
        monitor.actualizarCotizacion("USD", 1210.0);
        monitor.actualizarCotizacion("EUR", 1230.0);
        //Desuscribo el gráfico y pruebo una actualización más
        monitor.desuscribir(grafico);
        monitor.actualizarCotizacion("USD", 1190.0);
    }
}