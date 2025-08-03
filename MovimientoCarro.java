public class MovimientoCarro implements Estrategia_Movimiento{
    private Boolean traffic;

    public MovimientoCarro(Boolean traffic) {
        this.traffic = traffic;
    }

    @Override
    public double calcularTiempo(Double distancia) {
        if (traffic){
            return distancia/40;
        }else {
            return distancia/80;
        }
    }
}
