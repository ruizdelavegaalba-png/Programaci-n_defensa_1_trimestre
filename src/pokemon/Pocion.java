package pokemon;

public class Pocion {
    //Atritutos de Pocion
    private int puntosRestaurados;
    private double precio;
    //Constructor completo
    public Pocion(int puntosRestaurados, double precio) {
        this.puntosRestaurados = puntosRestaurados;
        this.precio = precio;
    }
    //Constructor vacío
    public Pocion() {
    }
    //Getters y Setters
    public int getPuntosRestaurados() {
        return puntosRestaurados;
    }

    public void setPuntosRestaurados(int puntosRestaurados) {
        this.puntosRestaurados = puntosRestaurados;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    // Metodo que restaura puntos de salud al Pokémon indicado
    public void curar(Pokemon pokemon) {
        pokemon.setPuntosSalud(pokemon.getPuntosSalud() + puntosRestaurados);
    }
    // Metodo que devuelve el precio con el impuesto aplicado
    public double getPrecioconImpuesto ( double impuesto){
        return this.precio + (this.precio * impuesto / 100) ;
    }
    //Representación en texto de posicion
    @Override
    public String toString() {
        return "Pocion:" + this.precio + "Pokédólares" ;
    }
}
