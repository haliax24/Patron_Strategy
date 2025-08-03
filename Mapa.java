public class Mapa {
    private Ubicacion ubicacionActual;
    private Estrategia_Movimiento estrategiaMovimiento;

    public Mapa(Ubicacion ubicacionActual, Estrategia_Movimiento estrategiaMovimiento) {
        this.ubicacionActual = ubicacionActual;
        this.estrategiaMovimiento = estrategiaMovimiento;
    }

    public Double calcularTiempoLlegada(Ubicacion ubicacion){
        Double distancia = ubicacionActual.calcularDistancia(ubicacion);
        return estrategiaMovimiento.calcularTiempo(distancia);

    }

    public void setEstrategiaMovimiento(Estrategia_Movimiento estrategiaMovimiento) {
        this.estrategiaMovimiento = estrategiaMovimiento;
    }
}
