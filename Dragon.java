package Evaluacion;

public class Dragon extends Personaje{
    
    private Integer altura;
    private String color;
    
    public Dragon(String secreto, String nombre, Integer vidas, Integer nivel, Integer edad, String tipo, Integer altura, String color){
        super(secreto, nombre, vidas, nivel, edad, tipo); 
        
        this.altura = altura;
        this.color = color;
    }

    public Integer getAltura() {
        return altura;
    }
    public String getColor() {
        return color;
    } 

    @Override
    public void InfoPersonaje() {

        super.InfoPersonaje();
        System.out.println("Altura Máxima: "+getAltura()+ " mtrs");
        System.out.println("Color de fuego: "+getColor());
        System.out.println("--------------------------------------------------");
    }

}
