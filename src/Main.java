import personas.Entrenador;
import personas.LiderGimnasio;
import pokemon.Pocion;
import pokemon.Pokemon;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Creamos 4 pokemon y imprimimos toString
        Pokemon pikachu = new Pokemon("Pikachu", 25, 100, 55, Pokemon.tipo.NORMAL);
        Pokemon charizard = new Pokemon("Charizard", 36, 150, 84, Pokemon.tipo.FUEGO);
        Pokemon squirtle = new Pokemon("Squirtle", 16, 80, 48, Pokemon.tipo.AGUA);
        Pokemon bulbasaur = new Pokemon("Bulbasaur", 18, 90, 49, Pokemon.tipo.PLANTA);
        System.out.println(pikachu.toString());
        System.out.println(charizard.toString());
        System.out.println(squirtle.toString());
        System.out.println(bulbasaur.toString());
        //Ejecutar 2 ataques y imprimir los puntos restantes del pokemon atacado
        System.out.println("Pikachu ataca a Squirtle");
        pikachu.ataque(squirtle);
        System.out.println("Puntos de salud de Squirtle: " + squirtle.getPuntosSalud());
        System.out.println("Bulbasaur ataca a Charizard");
        bulbasaur.ataque(charizard);
        //Creamos una poción, para curar a un Pokémon atacado e imprimir los puntos de salud restantes
        System.out.println("Bulbasaur ataca a Charizard: " + bulbasaur.getPuntosSalud());
        Pocion Pocion = new Pocion(30, 200.0);
        System.out.println("Curando a Squirtle con una pocion");
        Pocion.curar(squirtle);
        System.out.println("Puntos de salud de Squirtle despues de curarlo: " + squirtle.getPuntosSalud());
        //Creamos 2 entrenadores y imprimimos toString
        Entrenador ash = new Entrenador("ash", 10 , pikachu, 6, 5, Entrenador.clase.DOMINGUERO);
        Entrenador gary = new Entrenador("gary", 10, charizard, 8, 7, Entrenador.clase.MONTANYERO);
        System.out.println(ash.toString());
        System.out.println(gary.toString());
        // Creamos un líder de gimnasio e imprimir su toString
        LiderGimnasio Brock = new LiderGimnasio("Brock", 15, squirtle, 2, "Kanto", "Ciudad celeste", true);
        System.out.println(Brock.toString());
    }
}