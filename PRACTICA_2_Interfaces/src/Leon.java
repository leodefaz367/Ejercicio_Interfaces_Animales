public class Leon extends Animal{
    private boolean come;

    public Leon(String nombre, int edad, boolean come) {
        super(nombre, edad);
        this.come = come;
    }

    @Override
    public void hacerSonido() {
        System.out.println("Rugeee");
    }

    @Override
    public boolean comer() {
        if (come==true){
            System.out.println("Ya comio");
            return true;
        }else {
            System.out.println("Aun no come");
            return false;
        }
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("======LEON=======");
        System.out.println("Nombre: "+ getNombre());
        System.out.println("Edad: "+ getEdad() + " años");
        System.out.print("Sonido: ");
        hacerSonido();
        comer();
    }
}
