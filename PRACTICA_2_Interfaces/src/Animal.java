public abstract class Animal {
    private String nombre;
    private int edad;

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public abstract void hacerSonido();

    public abstract boolean comer();

    public abstract void mostrarInformacion();

    public int getEdad() {
        return edad;
    }

    public String getNombre() {
        return nombre;
    }
}
/*
* Si lo ponemos como abstrato daria un error y obligaria a la calse Leon a implementarlo, rompiendo logica en el programa, ahora si lo ponemos como metodo normal, no deberia ser implementado en Leon
* */
