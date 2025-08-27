abstract class Ser {
    private String nombre;
    private String raza;
    private int energia;
    private String secreto;

    public Ser(String nombre, String raza, int energia, String secreto) {
        this.nombre = nombre;
        this.raza = raza;
        this.energia = energia;
        this.secreto = secreto;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }

    public int getEnergia() { return energia; }
    public void setEnergia(int energia) {
        if (energia >= 0) {
            this.energia = energia;
        }
    }

    public String getSecreto() { return secreto; }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Raza: " + raza);
        System.out.println("Energía: " + energia);
        System.out.println("Secreto: " + secreto);
    }

    public abstract void actuar();
}

class Guerrero extends Ser {
    public Guerrero(String nombre, String raza, int energia, String secreto) {
        super(nombre, raza, energia, secreto);
    }

    @Override
    public void actuar() {
        System.out.println(getNombre() + "demuestra su fuerza en combate");
    }
}

class Sabio extends Ser {
    public Sabio(String nombre, String raza, int energia, String secreto) {
        super(nombre, raza, energia, secreto);
    }

    @Override
    public void actuar() {
        System.out.println(getNombre() + "comparte su sabiduría e inteligencia");
    }
}

class Misterioso extends Ser {
    public Misterioso(String nombre, String raza, int energia, String secreto) {
        super(nombre, raza, energia, secreto);
    }

    @Override
    public void actuar() {
        System.out.println(getNombre() + "sorprende con una habilidad inesperada");
    }
}

public class zelda {
    public static void main(String[] args) {
        Ser guerrero = new Guerrero("link", "Humano", 950, "Tiene miedo a fallar");
        Ser sabio = new Sabio("Elandor", "Elfo", 870, "Conoce un secreto prohibido");
        Ser misterioso = new Misterioso("Nyx", "Desconocido", 1000, "Oculta su verdadero origen");

        guerrero.mostrarInfo();
        guerrero.actuar();

        System.out.println();
        sabio.mostrarInfo();
        sabio.actuar();

        System.out.println();
        misterioso.mostrarInfo();
        misterioso.actuar();
    }
}