package personas;

import pokemon.Pokemon;

public class Personas {
    //Atributos de personas
    private String nombre;
    private int edad;
    private Pokemon pokemonFavorito;
    private int numPokemon;
    //Constructor completo
    public Personas(String nombre, int edad, Pokemon pokemonFavorito, int numPokemon) {
        this.nombre = nombre;
        this.edad = edad;
        this.pokemonFavorito = pokemonFavorito;
        this.numPokemon = numPokemon;
    }
    //Constructor vacío
    public Personas() {
    }
    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Pokemon getPokemonFavorito() {
        return pokemonFavorito;
    }

    public void setPokemonFavorito(Pokemon pokemonFavorito) {
        this.pokemonFavorito = pokemonFavorito;
    }

    public int getNumPokemon() {
        return numPokemon;
    }

    public void setNumPokemon(int numPokemon) {
        this.numPokemon = numPokemon;
    }
    //Creamos un metodo que imprima un mensaje
    public void saludo(){
        System.out.println("Hola, soy" + this.nombre + "y mi Pokémon favorito es" + this.pokemonFavorito.getNombre());
    }
    //Representación en texto de Persona
    @Override
    public String toString() {
        return "Nombre (" + this.edad + "años)";
    }
}
