/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package reporte;

import ControladorBD.VehiculosFacade;
import Entiyis.Vehiculos;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

        
@ManagedBean(name = "vehiculos")
@RequestScoped
public class VehiculosBean {

    @EJB
    private VehiculosFacade vehiculosFacade;

    public List<Vehiculos> getVehiculos() {
        return vehiculosFacade.findAll();
    }
    
    public void exportarReporteCompletoPDF() throws JRException, IOException {
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("txt_usuario", "Usuario Dav");

        File jasper = new File(FacesContext.getCurrentInstance().getExternalContext().getRealPath("/ReporteVehiculos.jasper"));
        JasperPrint jasperPrint = JasperFillManager.fillReport(
                jasper.getPath(),
                parametros,
                new JRBeanCollectionDataSource(this.getVehiculos())
        );

        HttpServletResponse response = (HttpServletResponse) FacesContext.getCurrentInstance()
                .getExternalContext().getResponse();

        response.addHeader("Content-disposition", "attachment; filename=ReporteVehiculos.pdf");
        ServletOutputStream stream = response.getOutputStream();

        JasperExportManager.exportReportToPdfStream(jasperPrint, stream);
        stream.flush();
        stream.close();
        FacesContext.getCurrentInstance().responseComplete();
    }

        public void exportarReporteMazdaPDF() throws JRException, IOException {
        Map<String, Object> parametros = new HashMap<>();
        parametros.put("txt_usuario", "Usuario Dav");

        File jasper = new File(FacesContext.getCurrentInstance().getExternalContext().getRealPath("/ReporteVehiculos.jasper"));
        List<Vehiculos> todos = vehiculosFacade.findAll();
        List<Vehiculos> vehiculosMazda = new ArrayList<>();
        for (Vehiculos v : todos) {
            if (v.getMarca() != null && v.getMarca().equalsIgnoreCase("Mazda")) {
                vehiculosMazda.add(v);
            }
        }

        JasperPrint jasperPrint = JasperFillManager.fillReport(
                jasper.getPath(),
                parametros,
                new JRBeanCollectionDataSource(vehiculosMazda)
        );

        HttpServletResponse response = (HttpServletResponse) FacesContext.getCurrentInstance()
                .getExternalContext().getResponse();

        response.addHeader("Content-disposition", "attachment; filename=ReporteMazda.pdf");
        ServletOutputStream stream = response.getOutputStream();

        JasperExportManager.exportReportToPdfStream(jasperPrint, stream);

        stream.flush();
        stream.close();
        FacesContext.getCurrentInstance().responseComplete();
    }
}




