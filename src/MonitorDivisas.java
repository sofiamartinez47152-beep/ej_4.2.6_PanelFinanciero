import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class MonitorDivisas{
    //Guardo el último valor de cada divisa para calcular la diferencia del ciclo
    private Map<String, Double> valoresAnteriores;
    //Uso CopyOnWriteArrayList para evitar errores si alguien se suscribe o sale durante la notificación
    private List<ObservadorDivisa> suscriptores;
    public MonitorDivisas(){
        this.valoresAnteriores = new HashMap<>();
        this.suscriptores = new CopyOnWriteArrayList<>();
    }
    public void suscribir(ObservadorDivisa suscriptor){
        if(suscriptor != null && !suscriptores.contains(suscriptor)){
            suscriptores.add(suscriptor);
        }
    }
    public void desuscribir(ObservadorDivisa suscriptor){
        suscriptores.remove(suscriptor);
    }
    //Envía la nueva estructura de datos a todos los paneles suscriptos
    private void notificar(CotizacionDivisa cotizacion){
        for (ObservadorDivisa suscriptor : suscriptores){
            suscriptor.actualizar(cotizacion);
        }
    }
    public void actualizarCotizacion(String divisa, double nuevoValor){
        if(nuevoValor <= 0){
            return;
        }
        //Si ya tenía un valor previo calculo el porcentaje
        double variacion = 0.0;
        if(valoresAnteriores.containsKey(divisa)){
            double valorAnterior = valoresAnteriores.get(divisa);
            variacion = ((nuevoValor - valorAnterior) / valorAnterior) * 100;
        }
        //Actualizo el valor guardado para el próximo ciclo
        valoresAnteriores.put(divisa, nuevoValor);
        CotizacionDivisa cotizacion = new CotizacionDivisa(divisa, nuevoValor, variacion);
        System.out.printf("\n[Mercado] %s actualizado a $%.2f (%.2f%%)%n", divisa, nuevoValor, variacion);

        notificar(cotizacion);
    }
}