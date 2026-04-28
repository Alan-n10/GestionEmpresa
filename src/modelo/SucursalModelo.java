
package modelo;

public class SucursalModelo {
    public int IdSucursal;
    public String Nombre;
    public String Direccion;
    public String telefono;
    public String ciudad;
    
    public SucursalModelo(){
    
    }

    public SucursalModelo(int IdSucursal, String Nombre, String Direccion, String telefono, String ciudad) {
        this.IdSucursal = IdSucursal;
        this.Nombre = Nombre;
        this.Direccion = Direccion;
        this.telefono = telefono;
        this.ciudad = ciudad;
    }
    

    public int getIdSucursal() {
        return IdSucursal;
    }

    public void setIdSucursal(int IdSucursal) {
        this.IdSucursal = IdSucursal;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getDireccion() {
        return Direccion;
    }

    public void setDireccion(String Direccion) {
        this.Direccion = Direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    
    
}
