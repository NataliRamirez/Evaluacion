package Evaluacion;

public class Elfo extends Personaje{
    
    private Integer cantDimensiones;
    private String elemento;

    public Elfo(String secreto, String nombre, Integer vidas, Integer nivel, Integer edad, String tipo, Integer cantDimensiones, String elemento){
        super(secreto, nombre, vidas, nivel, edad, tipo);

        this.cantDimensiones = cantDimensiones;
        this.elemento = elemento;
    }

    public Integer getCantDimensiones() {
        return cantDimensiones;
    }

    public String getElemento() {
        return elemento;
    }

    @Override
    public void InfoPersonaje() {

        super.InfoPersonaje();
        System.out.println("Cantidad de dimensiones visitadas: "+getCantDimensiones());
        System.out.println("Elemento: "+getElemento());
        System.out.println("--------------------------------------------------");
    }
}
