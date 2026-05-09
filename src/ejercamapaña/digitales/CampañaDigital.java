package ejercamapaña.digitales;

public class CampañaDigital {
    private String nombreCampana;
    private int clics;
    private int conversiones;


    public CampañaDigital(String nombreCampana,int clics, int conversiones){
        this.nombreCampana= nombreCampana;
        setClics(clics);
        this.conversiones=conversiones;


    }

    public int getClics() {
        return clics;
    }

    public String getNombreCampana() {
        return nombreCampana;
    }

    public int getConversiones() {
        return conversiones;
    }

    public void setNombreCampana(String nombreCampana) {
        this.nombreCampana = nombreCampana;
    }

    public void setClics(int clics) {
        if(clics>0){
            this.clics = clics;
        }

    }

    public void setConversiones(int conversiones) {
        this.conversiones = conversiones;
    }
    public double tasaconvencional(){
        return (conversiones* 100.0)/clics;
    }
    public void mostrarReportes(){
        System.out.println("Nombre campana"+nombreCampana);
        System.out.println("Clics"+clics);
        System.out.println("conversiones"+conversiones);
        System.out.printf("Tasa de conversion %.2f",tasaconvencional());
    }
}
