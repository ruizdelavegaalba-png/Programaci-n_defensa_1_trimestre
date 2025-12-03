package personas;

import pokemon.Pokemon;

public class Entrenador extends  Personas{
    //Atributos de Entrenador
    private  int medallas;
    public enum clase{ DOMINGUERO, CAZABICHOS, MONTANYERO, PESCADOR, ORNITOLOGO}
    private  clase clase;
    //Constructor vacío
    public Entrenador(String nombre, int edad, Pokemon pokemonFavorito, int numPokemon, int medallas, clase clase) {
        super(nombre, edad, pokemonFavorito, numPokemon);
        this.medallas = medallas;
        this.clase = clase;
    }
    //Constructor vacio
    public Entrenador() {
    }
    //Constructor con todos los metodos y medallas al 0
    public Entrenador(String nombre, int edad, Pokemon pokemonFavorito, int numPokemon, clase clase) {
        super(nombre, edad, pokemonFavorito, numPokemon);
        this.medallas = 0;
        this.clase = clase;
    }
    // Getters y Setters
    public int getMedallas() {
        return medallas;
    }

    public void setMedallas(int medallas) {
        this.medallas = medallas;
    }

    public clase getClase() {
        return clase;
    }

    public void setClase(clase clase) {
        this.clase = clase;
    }
    // Creamos un metodo que sume el numero de medallas a medallas
    public void ganarMedallas( int numMedallas){
        this.medallas += numMedallas;
    }
    //Creamos metodo un que nos devuelva true si las medallas son mayor o igual que 8
    public boolean ligaDisponible(){
        return this.medallas >= 8;
    }
    // Representación en texto del Entrenador
    @Override
    public String toString() {
        return this.clase + this.getNombre() + "(" + this.getEdad() + " años)";
    }
}
