/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smartocupation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author javie
 */
public class AlquilerDAO {

    public List<TablaViviendaAlquiler> listaAlquiler(Integer codRef, Integer numExp, java.sql.Date fechaEnt, java.sql.Date tiempoEst, String estadoCobro) {

        String sql = """
                     SELECT v.cod_ref, a.num_exp, a.fecha_ent, a.tiempo_est, a.estado_cobro, 
                     a.id_alquiler, a.id_vivienda, a.nombre_cliente, a.dni_cliente, a.tlf_cliente, a.facturacion 
                     FROM alquiler a 
                     INNER JOIN vivienda v 
                     ON a.id_vivienda = v.id_vivienda 
                     WHERE v.cod_ref = ? 
                     AND a.num_exp = ? 
                     AND a.fecha_ent BETWEEN ? AND ? 
                     AND a.estado_cobro = ? 
                     """;

        List<TablaViviendaAlquiler> obtenerCampos = new ArrayList<>();
        try (Connection con = MySQLConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql);) {

            ps.setInt(1, codRef);
            ps.setInt(2, numExp);
            ps.setDate(3, fechaEnt);
            ps.setDate(4, tiempoEst);
            ps.setString(5, estadoCobro);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                TablaViviendaAlquiler vivienda = new TablaViviendaAlquiler(
                        rs.getInt("cod_ref"),
                        rs.getInt("num_exp"),
                        rs.getDate("fecha_ent"),
                        rs.getDate("tiempo_est"),
                        rs.getString("estado_cobro"),
                        rs.getString("nombre_cliente"),
                        rs.getString("dni_cliente"),
                        rs.getInt("tlf_cliente"),
                        rs.getDouble("facturacion"));
                obtenerCampos.add(vivienda);

            }

        } catch (SQLException e) {

            throw new RuntimeException("error " + e.getMessage(), e);

        }
        return obtenerCampos;
    }

}
