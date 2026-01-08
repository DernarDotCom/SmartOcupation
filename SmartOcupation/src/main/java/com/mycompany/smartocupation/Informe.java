/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.smartocupation;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;

/**
 *
 * @author javie
 */
public class Informe {
    public void generateReport(TablaViviendaAlquiler alqRep) {
        try {
            String pdfExp = "alquiler_" + alqRep.getCodRef() + ".pdf";
            
            String rutaProyecto = System.getProperty("user.dir");//Guardo en una variable la ruta.
            
            Path ruta = Paths.get(rutaProyecto, "src", "main", "java", "com", "mycompany", "smartocupation", "informe.jasper");//Se construyo la ruta del .jasper

            //Cargo el fichero del Jasper
            JasperReport jasperReport = (JasperReport)JRLoader.loadObject(ruta.toFile());
            
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("Alquiler",alqRep);//Coloco los datos en el archivo.
           
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new JREmptyDataSource());

            //Construyo la ruta del pdf.
            Path rutaPdf = Paths.get(rutaProyecto, "src", "main", "java", "com", "mycompany", "smartocupation", pdfExp);
            JasperExportManager.exportReportToPdfFile(jasperPrint, rutaPdf.toString());

            
        } catch (JRException ex) {
            System.out.println("Error " + ex.getMessage());
        }
    }
}
