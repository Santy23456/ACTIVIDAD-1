public class Personaje {

    private String nombre;
    private int nivel;
    private int experiencia;
    private int vida;
    private boolean vivo;

    public Personaje(String nombre) {
        this.nombre = nombre;
        this.nivel = 1;
        this.experiencia = 0;
        this.vida = 500;
        this.vivo = true;
    }

    public void ganarExperiencia(int puntos) {
        if (this.vivo) {
            this.experiencia += puntos;
            System.out.println(nombre + " ganó " + puntos + " puntos de experiencia");
        }
    }

    public int subirNivel() {
        this.experiencia = 0;
        return nivel++;
    }

    public void recibirDaño(int puntos) {
        this.vida -= puntos;
        if (this.vida <= 0) {
            this.vida = 0;
            this.vivo = false;
            System.out.println(nombre + " has muerto.");
        } else {
            System.out.println(nombre + " has recibió daño tu vida restante es: " + vida);
        }
    }

    public void curarse(int puntos) {
        if (this.vivo) {
            this.vida += puntos;
            System.out.println(nombre + " Te has curado tu vida actual: " + vida);
        }
    }

    public void mostrarEstado() {
        System.out.println("--- ESTADO DEL PERSONAJE ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Nivel: " + nivel);
        System.out.println("Experiencia: " + experiencia);
        System.out.println("Vida: " + vida);
        System.out.println("Estado: " + (vivo ? "Vivo" : "Muerto"));
    }
    public String getNombre() { return nombre; }
}
