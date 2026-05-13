public class Pinguino extends Animal implements Nadador{
    private boolean come;
    public Pinguino(String nombre, int edad, boolean come) {
        super(nombre, edad);
        this.come=come;
    }

    @Override
    public void hacerSonido() {
        System.out.println("Piio, pio");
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
    public void nadar() {
        System.out.println("SI puede nadar");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("======PINGUINO=======");
        System.out.println("Nombre: "+ getNombre());
        System.out.println("Edad: "+ getEdad() + " semanas");
        System.out.print("Sonido: ");
        hacerSonido();
        comer();
        nadar();
    }
}
