public class Main {
    public static void main() {
        Leon l=new Leon("Mr T", 2, true);
        Pinguino p = new Pinguino("Skipper",3,false);
        Aguila a = new Aguila("Juan", 9, true);
        Pato p1 = new Pato("Lucas", 10, false);
        l.mostrarInformacion();
        p.mostrarInformacion();
        a.mostrarInformacion();
        p1.mostrarInformacion();
        }
}