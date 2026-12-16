/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controladores;

import ControladorBD.VehiculosFacade;
import Entiyis.Vehiculos;
import java.io.Serializable;
import java.util.List;
import javax.ejb.EJB;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

@Named(value = "crudController")
@SessionScoped
public class CrudController implements Serializable {

    @EJB
    private VehiculosFacade vehiculosFacade;
    private Vehiculos vehiculoEditar;


    public List<Vehiculos> getListaVehiculos() {
        return vehiculosFacade.findAll();
    }

    public void eliminarVehiculo(Integer id) {
        try {
            vehiculosFacade.remove(vehiculosFacade.find(id));
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Eliminado", "Vehículo eliminado correctamente"));
        } catch(Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo eliminar el vehículo"));
        }
    }

    public String pEdicion(Vehiculos vehiculo) {
        this.vehiculoEditar = vehiculo;
        return "editarVehiculo?faces-redirect=true";
    }


    public String actualizarVehiculo() {
        try {
            vehiculosFacade.edit(vehiculoEditar);
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Actualizado", "Vehículo actualizado correctamente"));
        } catch(Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se pudo actualizar el vehículo"));
            return null;
        }
        return "crudVehiculos?faces-redirect=true";
    }

    public Vehiculos getVehiculoEditar() {
        return vehiculoEditar;
    }

    public void setVehiculoEditar(Vehiculos vehiculoEditar) {
        this.vehiculoEditar = vehiculoEditar;
    }
}