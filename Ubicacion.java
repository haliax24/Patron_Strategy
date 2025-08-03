public class Ubicacion {
    private double latitud;
    private double longitud;
    public Ubicacion(double latitud, double longitud){
        this.latitud=latitud;
        this.longitud=longitud;
    }

    public Double calcularDistancia(Ubicacion ubicacion){
        Double latitudDistancia= Math.pow(this.latitud-ubicacion.latitud,2);
        Double longitudDistancia= Math.pow(this.longitud-ubicacion.longitud,2);
        return Math.sqrt(latitudDistancia+latitudDistancia);
    }
}
