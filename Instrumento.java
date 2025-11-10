public abstract class Instrumento extends InstrumentoProfesional {
    protected double precio;
    public void afinar() {
        System.out.println("Afinemos el instrumento musical");
    }

    public abstract void tocar();

    public abstract void limpiar();

    public abstract void vender(double precio);

    
}
