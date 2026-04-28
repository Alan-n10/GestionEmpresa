package controlador;

import Dao.SucursalDao;
import modelo.SucursalModelo;




public class SucursalController {
    SucursalDao dao = new SucursalDao();
    
    
   public boolean insertar(SucursalModelo s) { 
       return dao.insertar(s);   
   }
   
   public boolean actualizar (SucursalModelo s){
       return dao.actualizar(s);
   }
   
   public boolean eliminar (int Id){
       return dao.eliminar(Id);
   }

   public SucursalModelo consultar (int Id){
       return dao.consultar(Id);
   }
}
