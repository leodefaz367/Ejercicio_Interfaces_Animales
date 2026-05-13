public class Pato extends Animal implements Volador, Nadador{
    public boolean come;
    public Pato(String nombre, int edad, boolean come) {
        super(nombre, edad);
        this.come=come;
    }

    @Override
    public void nadar() {
        System.out.println("SI puede nadar");
    }

    @Override
    public boolean volar() {
        if(getEdad()>=9){
            System.out.println("Ya puede volar");
            return true;
        }else {
            System.out.println("Aun no puede volar");
            return false;
        }
    }

    @Override
    public void hacerSonido() {
        System.out.println("Pio pio");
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
        System.out.println("======PATO=======");
        System.out.println("Nombre: "+ getNombre());
        System.out.println("Edad: "+ getEdad()+ " semanas");
        System.out.print("Sonido: ");
        hacerSonido();
        comer();
        volar();
        nadar();
    }
}
