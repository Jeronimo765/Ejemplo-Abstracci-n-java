public class Violin extends Instrumento {
    @Override
    public void tocar() {
        System.out.println("Toco el violín de la forma correcta");
    }

    @Override
    public void limpiar() {
        System.out.println("Limpiando el violín con un paño suave");
    }

    @Override
    public void hacerMantenimiento() {
        System.out.println("Revisando el arco y las cuerdas del violín");
    }

    @Override
    public void vender(double precio) {
        this.precio = precio;
        System.out.println("El violín se vendió en $" + precio);
    }
}
