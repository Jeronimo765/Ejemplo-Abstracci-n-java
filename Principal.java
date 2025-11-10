public class Principal {
    public static void main(String[] args) {
        Guitarra miGuitarra = new Guitarra();
        miGuitarra.setTipo("Acústica");

        System.out.println("Es de tipo " + miGuitarra.getTipo());
        miGuitarra.cambiarCuerdas();
        miGuitarra.tocar();
        miGuitarra.afinar();
        miGuitarra.hacerMantenimiento();
        miGuitarra.vender(4567);

        Violin miViolin = new Violin();
        miViolin.afinar();
        miViolin.tocar();
    }
}
