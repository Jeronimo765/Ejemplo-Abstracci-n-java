public class Guitarra extends Instrumento {
    private String tipo;

    public void cambiarCuerdas() {
        System.out.println("Cambia las cuerdas de la guitarra");
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public void limpiar() {
        System.out.println("Limpiando la guitarra cuidadosamente");
    }

    @Override
    public void tocar() {
     
        System.out.println("Se va a vender la guitarra en $" + precio);
    }

    @Override
    public void hacerMantenimiento() {
        System.out.println("Vamos a hacer el mantenimiento de la guitarra");
    }

    @Override
    public void vender(double precio) {
        this.precio = precio;
        System.out.println("La guitarra se vendió en $" + precio);
    }
}
