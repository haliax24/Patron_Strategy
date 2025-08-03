public class MovimientoCaminando implements Estrategia_Movimiento{
    @Override
    public double calcularTiempo(Double distancia) {
        return distancia/5;
    }
}
