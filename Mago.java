package Evaluacion;

public class Mago extends Personaje{

    private Integer nivelMagia;
    private String tipoMagia;

    public Mago(String secreto, String nombre, Integer vidas, Integer nivel, Integer edad, String tipo, Integer nivelMagia, String tipoMagia){
        super(secreto, nombre, vidas, nivel, edad, tipo);

        this.nivelMagia = nivelMagia;
        this.tipoMagia = tipoMagia;

    }

    public Integer getNivelMagia() {
        return nivelMagia;
    }

    public String getTipoMagia() {
        return tipoMagia;
    }

    @Override

    public void InfoPersonaje() {

        super.InfoPersonaje();
        System.out.println("Nivel mágico: "+getNivelMagia());
        System.out.println("Tipo de magia: "+getTipoMagia());
        System.out.println("--------------------------------------------------");
    }



}
