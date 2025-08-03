//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            Ubicacion ubicacion1= new Ubicacion(50.0,100.0);
            Ubicacion ubicacion2= new Ubicacion(20.0,300.0);
            Mapa mapa= new Mapa(ubicacion1 , new MovimientoCaminando());
        System.out.println(mapa.calcularTiempoLlegada(ubicacion2));
        mapa.setEstrategiaMovimiento(new MovimientoCarro(false));
        System.out.println(mapa.calcularTiempoLlegada(ubicacion2));
    }
}