
package Dao;

import Conexion.CreateConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import modelo.SucursalModelo;
import java.sql.ResultSet;


public class SucursalDao {
      
     public boolean insertar(SucursalModelo s) {
        try {
            CreateConnection cc = new CreateConnection();   
            Connection conn = cc.getConnection();
            
            String sql = "INSERT INTO sucursal (nombre, direccion, telefono, ciudad) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, s.getNombre());
            ps.setString(2, s.getDireccion());
            ps.setString(3, s.getTelefono());
            ps.setString(4, s.getCiudad());

            ps.executeUpdate();
            conn.close();
            return true; // éxito
        } catch (Exception e) {
            System.out.println("Error insertar: " + e.getMessage());
            return false; // falló
        }
    } 
     
     public boolean actualizar(SucursalModelo s) {
        try {
            CreateConnection cc = new CreateConnection();   
            Connection conn = cc.getConnection();
            
             String sql = "UPDATE sucursal SET nombre=?, direccion=?, telefono=?, ciudad=? WHERE id_sucursal=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, s.getNombre());
            ps.setString(2, s.getDireccion());
            ps.setString(3, s.getTelefono());
            ps.setString(4, s.getCiudad());
            ps.setInt(5, s.getIdSucursal());

            ps.executeUpdate();
            conn.close();
            return true; // éxito
        } catch (Exception e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            return false; // falló
        }
    } 
     
     
      public boolean eliminar(int Id) {
        try {
            CreateConnection cc = new CreateConnection();   
            Connection conn = cc.getConnection();
            
             String sql = "DELETE FROM sucursal WHERE id_sucursal=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setInt(1, Id);

            ps.executeUpdate();
            conn.close();
            return true;
        } catch (Exception e) {
            System.out.println("Error al Eliminar Sucursal: " + e.getMessage());
            return false; 
        }
    } 
      
    public SucursalModelo consultar ( int Id){         
        try {
            CreateConnection cc = new CreateConnection();
            Connection conn = cc.getConnection();
            SucursalModelo s = new SucursalModelo();

            String sql = "SELECT * FROM sucursal WHERE id_sucursal=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1,Id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                s.setIdSucursal(rs.getInt("id_sucursal"));
                s.setNombre(rs.getString("nombre"));
                s.setDireccion(rs.getString("direccion"));
                s.setTelefono(rs.getString("telefono"));
                s.setCiudad(rs.getString("ciudad"));
                conn.close();
                return s;
            }

        }catch (Exception e){
           System.out.println("Error al consultar Sucursal " + e.getMessage());
        }
        return null;   
    }  
}
      
