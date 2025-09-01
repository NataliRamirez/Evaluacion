package Evaluacion;

public class Personaje {

    private String secreto;
    private String nombre;
    private Integer vidas;
    private Integer nivel;
    private Integer edad;
    private String tipo;

    public Personaje(String secreto, String nombre, Integer vidas, Integer nivel, Integer edad, String tipo){

        this.secreto = secreto;
        this.nombre = nombre;
        this.vidas = vidas; 
        this.nivel = nivel;
        this.edad = edad;
        this.tipo = tipo;

    }

    public String getSecreto() {
        return secreto;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getVidas() {
        return vidas;
    }

    public Integer getNivel() {
        return nivel;
    }

    public Integer getEdad() {
        return edad;
    }

    public String getTipo() {
        return tipo;
    }

    public void InfoPersonaje() {
        System.out.println("--------------Información Personaje---------------");
        System.out.println("Tipo: "+getTipo());
        System.out.println("Nombre: "+getNombre());
        System.out.println("Edad: "+getEdad()+" añitos");
        System.out.println("Nivel: "+getNivel());
        System.out.println("Vidas: "+getVidas());
        System.out.println("Secreto: "+getSecreto());

    }

}
