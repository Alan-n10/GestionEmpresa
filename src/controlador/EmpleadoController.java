
package controlador;
import modelo.EmpleadoModelo;
import Dao.EmpleadoDao;



public class EmpleadoController {
    EmpleadoDao dao = new EmpleadoDao();
    
    public boolean insertar(EmpleadoModelo e){
        return dao.insertar (e);
    }
    
    public boolean actualizar(EmpleadoModelo e){
        return dao.actualizar(e);
    }
    
    public boolean eliminar (int Id){
        return dao.eliminar(Id);
    }
}
