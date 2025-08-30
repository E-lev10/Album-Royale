package personajes;

public abstract class personaje {
    protected String nombre;
    protected String tipo;
    protected int elixir;
    protected String categoria; // Tropa / Hechizo / Estructura
    protected int salud;
    protected int dano;
    protected String habilidad;
    protected String rutaImagen; // "/imagenes/archivo.png"

    public personaje(String nombre, String tipo, String categoria,int elixir, int salud, int dano, String habilidad, String rutaImagen) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.categoria = categoria;
        this.elixir = elixir;
        this.salud = salud;
        this.dano = dano;
        this.habilidad = habilidad;
        this.rutaImagen = rutaImagen;
    }

    public String getNombre() { return nombre; }
    public String getTipo(){return tipo;}
    public String getCategoria() { return categoria; }
    public int getElixir(){return elixir;}    
    public int getSalud() { return salud; }
    public int getDano() { return dano; }
    public String getHabilidad() { return habilidad; }
    public String getRutaImagen() { return rutaImagen; }

    public String mostrarInfo() {
        return "Nombre: " + nombre +
               "\nTipo: " + tipo +  
               "\nCategoría: " + categoria +
               "\nCoste De Elixir: " + elixir +
               "\nSalud: " + salud +
               "\nDaño: " + dano +
               "\nHabilidad: " + habilidad;
    }
}
