package pokemon;

public class Pokemon {
    //Atributos de Pokemon
    private String nombre;
    private int nivel;
    private int puntosSalud;
    private int ataques;
    public enum tipo {NORMAL, FUEGO, AGUA, PLANTA, SINIESTRO, PSIQUICO}
    private tipo Tipo;
    //Constructor completo
    public Pokemon(String nombre, int nivel, int puntosSalud, int ataques, tipo tipo) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.puntosSalud = puntosSalud;
        this.ataques = ataques;
        Tipo = tipo;
    }
    //Constructor vacio
    public Pokemon() {
    }
    //Constructor con todos los atributos y tipo a normal
    public Pokemon(String nombre, int nivel, int puntosSalud, int ataques) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.puntosSalud = puntosSalud;
        this.ataques = ataques;
        this.Tipo = tipo.NORMAL;
    }
    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getPuntosSalud() {
        return puntosSalud;
    }

    public void setPuntosSalud(int puntosSalud) {
        this.puntosSalud = puntosSalud;
    }

    public int getAtaques() {
        return ataques;
    }

    public void setAtaques(int ataques) {
        this.ataques = ataques;
    }

    public tipo getTipo() {
        return Tipo;
    }

    public void setTipo(tipo tipo) {
        Tipo = tipo;
    }
    //Metodo que indica si el Pokémon está debilitado (sin puntos de salud)
    public boolean debilidad(){
        return this.puntosSalud <= 0;
    }
    //Metodo que resta puntos de salud al Pokémon atacado según el ataque de este Pokémon
    public void ataque( Pokemon pokemon){
          pokemon.puntosSalud -= this.ataques;
    }
    //Representación del texto de Pokemon
    @Override
    public String toString() {
        return this.nombre +"(nivel" + this.nivel + "): ";
    }
}
