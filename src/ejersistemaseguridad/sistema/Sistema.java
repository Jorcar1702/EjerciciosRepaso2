package ejersistemaseguridad.sistema;

public class Sistema {
    private String nombreSistema;
    private int intentosFallidos;

    // Constructor

    public Sistema(String nombreSistema){
        this.nombreSistema = nombreSistema;
        intentosFallidos =0;

    }

    public String getNombreSistema() {
        return nombreSistema;
    }

    public void setNombreSistema(String nombreSistema) {
        this.nombreSistema = nombreSistema;
    }

    public int getIntentosFallidos() {
        return intentosFallidos;
    }

    public void setIntentosFallidos(int intentosFallidos) {
        this.intentosFallidos = intentosFallidos;
    }

    public void registarIntentoFallido(){
        intentosFallidos++;
        System.out.println("Numero de registros fallidos"+intentosFallidos);
    }
    public void reiniciarContador(){
        intentosFallidos=0;
        System.out.println("Contador reiniciado");
    }
    public void mostrarEstado(){
        if(intentosFallidos>=3){
            System.out.println("Bloqueado");
        }else{
            System.out.println("no Bloqueado");
        }
    }
}
