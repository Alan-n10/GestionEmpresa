
package Dao;
import Conexion.CreateConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import modelo.EmpleadoModelo;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class EmpleadoDao {
    public boolean insertar(EmpleadoModelo e){
    try{
         CreateConnection cc = new CreateConnection();
         Connection conn = cc.getConnection();
         
         String sql = "INSERT INTO empleado (nombre, Dpi, puesto, salario, id_sucursal) VALUES(?, ?, ?, ?, ?)";
         PreparedStatement ps = conn.prepareStatement(sql);
         
         ps.setString(1, e.getNombre());
         ps.setString(2, e.getDPI());
         ps.setString(3, e.getPuesto());
         ps.setDouble(4, e.getSalario());
         ps.setInt(5, e.getIDsucursal());
         
         ps.executeUpdate();
         conn.close();
         
         return true;
         
    }catch(Exception ex){
        System.out.println("Error al insertar empleado" + ex.getMessage());
         return false;
     }
   }
    
    public boolean actualizar (EmpleadoModelo e){
        try{
            CreateConnection cc = new CreateConnection();
            Connection conn = cc.getConnection();
            
            String sql = "UPDATE empleado SET nombre=?, dpi=?, puesto=?, salario=?, id_sucursal=? WHERE id_empleado=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getDPI());
            ps.setString(3, e.getPuesto());
            ps.setDouble(4, e.getSalario());
            ps.setInt(5, e.getIDsucursal());
            ps.setInt(6, e.getIdEmpleado());
            
            ps.executeUpdate();
            conn.close();
            return true;
        }catch(Exception ex){
            System.out.println("No se pudo actualizar el empleado" + ex.getMessage());
            return false;
        }
            
    }
    
    public boolean eliminar (int Id){
        try {
            CreateConnection cc = new CreateConnection();
            Connection conn = cc.getConnection();
            
            String sql = "DELETE FROM empleado WHERE id_empleado=?";
            PreparedStatement ps = conn.prepareStatement(sql);
      
            ps.setInt(1, Id);
            ps.executeUpdate();
            conn.close();
            return true;
  
        }catch(Exception ex){
            System.out.println( "No se pudo eliminar" + ex.getMessage());
            return false;
            
        }
    }
}
