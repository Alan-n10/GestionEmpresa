
package modelo;

public class EmpleadoModelo {
    public int IdEmpleado;
    public String Nombre;
    public String DPI;
    public String Puesto;
    public double Salario;
    public int IDsucursal;

    public EmpleadoModelo() {
    }

    public EmpleadoModelo(int IdEmpleado, String Nombre, String DPI, String Puesto, Double Salario, int IDsucursal) {
        this.IdEmpleado = IdEmpleado;
        this.Nombre = Nombre;
        this.DPI = DPI;
        this.Puesto = Puesto;
        this.Salario = Salario;
        this.IDsucursal = IDsucursal;
    }

    public int getIdEmpleado() {
        return IdEmpleado;
    }

    public void setIdEmpleado(int IdEmpleado) {
        this.IdEmpleado = IdEmpleado;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getDPI() {
        return DPI;
    }

    public void setDPI(String DPI) {
        this.DPI = DPI;
    }

    public String getPuesto() {
        return Puesto;
    }

    public void setPuesto(String Puesto) {
        this.Puesto = Puesto;
    }

    public double getSalario() {
        return Salario;
    }

    public void setSalario(double Salario) {
        this.Salario = Salario;
    }

    public int getIDsucursal() {
        return IDsucursal;
    }

    public void setIDsucursal(int IDsucursal) {
        this.IDsucursal = IDsucursal;
    }

    
    
    
}
