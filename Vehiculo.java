
class Vehiculo {
    protected String marca;
    protected int anioFabricacion;
    protected double precioBase;
    protected boolean importado;

    public Vehiculo() {
        marca = "Sin marca";
        anioFabricacion = 2024;
        precioBase = 0.0;
        importado = false;// falta esto 
    }

    public Vehiculo(String marca, int anioFabricacion) {
        this.marca = marca;
        this.anioFabricacion = anioFabricacion;
        precioBase = 50000000;
        importado = false;
    }

    public Vehiculo(String marca, int anioFabricacion, double precioBase) {
        this.marca = marca;
        this.anioFabricacion = anioFabricacion;
        this.precioBase = precioBase;
        importado = false;
    }

    public Vehiculo(String marca, int anioFabricacion, double precioBase, boolean importado) {
        this.marca = marca;
        this.anioFabricacion = anioFabricacion;
        this.importado = importado;
        this.precioBase = precioBase * (importado ? 1.19 : 1.0);
//this.precioBase = precioBase * (importado = true ? 1.19 : 1.0);
    }

    public String getMarca() {
        return marca;
    }

    public double getPrecioBase() {
       // double precioBase = 0; esto no va 
        return precioBase; // retorna el atributo de la clase
    }

    public boolean esImportado() {
        return importado;
    }
// public boolean equals(Object obj) {
     //   Vehiculo otro = (Vehiculo) obj;
      //  return this.marca == otro.marca;
    //}  todo esto esta incorrecto falta la comparacion del string
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehiculo otro = (Vehiculo) obj;
        return java.util.Objects.equals(this.marca, otro.marca); // comparación de Strings
    }

    @Override
    public String toString() {
        return "Vehiculo [marca=" + marca + ", anio=" + anioFabricacion
                + ", precioBase=" + precioBase + ", importado=" + importado + "]";
    }
}