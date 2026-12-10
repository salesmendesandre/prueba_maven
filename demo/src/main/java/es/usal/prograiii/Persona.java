
package es.usal.prograiii;

/**
 * La mitica clase de programacion III
 * 
 * @author COPILOT
 */
public class Persona {
    private String nombre;
    private int altura;
    private double peso;

    public Persona() {
    }

    /**
     * Contructor con parametros
     * @param nombre
     * @param altura en cm
     * @param peso en kg
     */
    public Persona(String nombre, int altura, double peso) {
        this.nombre = nombre;
        this.altura = altura;
        this.peso = peso;
    }

    public static Persona desdeString(String cadena){
        if(cadena==null){
            throw new IllegalArgumentException("Parametros no validos");
        }

        String [] partes = cadena.split(",");
        if(partes.length != 3){
            throw new IllegalArgumentException("Parametros no validos");
        }

        try{
            int altura = Integer.parseInt(partes[1]);
            double peso = Double.parseDouble(partes[2]);
            return  new Persona(partes[0],altura,peso);
        }catch(Exception e){
            throw new IllegalArgumentException("Parametros no validos");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
}
