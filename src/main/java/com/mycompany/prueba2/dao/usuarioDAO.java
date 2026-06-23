package com.mycompany.prueba2.dao;

import com.mycompany.prueba2.conexion.conexionBD;
import com.mycompany.prueba2.modelo.usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class usuarioDAO {

    conexionBD cn = new conexionBD();

    public List<usuario> listar() {

        List<usuario> lista = new ArrayList<>();

        try {

            Connection con = cn.conectar();

            String sql = "SELECT * FROM usuarios";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                usuario u = new usuario();

                u.setId(rs.getInt("id"));
                u.setUsuario(rs.getString("usuario"));
                u.setContraseña(rs.getString("contraseña"));

                lista.add(u);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void guardar(usuario u){

        try {

            Connection con = cn.conectar();

            String sql =
                "INSERT INTO usuarios(usuario, contraseña) VALUES (?,?)";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setString(1, u.getUsuario());
            ps.setString(2, u.getContraseña());

            ps.executeUpdate();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
    public void eliminar(int id){

    try{

        Connection con = cn.conectar();

        String sql =
                "DELETE FROM usuarios WHERE id=?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(1, id);

        ps.executeUpdate();

    }catch(Exception e){
        e.printStackTrace();
    }
}
    public usuario buscar(int id){

    usuario u = new usuario();

    try{

        Connection con = cn.conectar();

        String sql =
                "SELECT * FROM usuarios WHERE id=?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){

            u.setId(rs.getInt("id"));
            u.setUsuario(rs.getString("usuario"));
            u.setContraseña(rs.getString("contraseña"));
        }

    }catch(Exception e){
        e.printStackTrace();
    }

    return u;
}
    public void actualizar(usuario u){

    try{

        Connection con = cn.conectar();

        String sql =
            "UPDATE usuarios SET usuario=?, contraseña=? WHERE id=?";

        PreparedStatement ps =
            con.prepareStatement(sql);

        ps.setString(1, u.getUsuario());
        ps.setString(2, u.getContraseña());
        ps.setInt(3, u.getId());

        ps.executeUpdate();

    }catch(Exception e){
        e.printStackTrace();
    }
}
}