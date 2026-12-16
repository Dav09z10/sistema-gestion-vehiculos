/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controladores;

import ControladorBD.VehiculosFacade;
import Entiyis.Vehiculos;
import javax.ejb.EJB;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

@Named(value = "vehiculosController")
@RequestScoped
public class VehiculosController {

    @EJB
    private VehiculosFacade vehiculosFacade;
    private Vehiculos vehiculo = new Vehiculos();

       public void insertarVehiculo() {
            String marca = vehiculo.getMarca();
            String placa = vehiculo.getPlaca();
            String color = vehiculo.getColor();
            int modelo = vehiculo.getModelo(); 

            if (marca == null || marca.trim().isEmpty() ||
                placa == null || placa.trim().isEmpty() ||
                color == null || color.trim().isEmpty() ||
                modelo <= 0) {
                FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Debe llenar todos los campos correctamente antes de insertar."));
                return;
            }
            vehiculosFacade.create(vehiculo);
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Éxito", "Vehículo almacenado correctamente"));
            vehiculo = new Vehiculos();
      }

        public void notificarCantidadCarros() {
            int cantidad = vehiculosFacade.count();
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Cantidad de vehículos:",
                                 "Hay " + cantidad + " vehículos almacenados en la base de datos."));
        }

        public Vehiculos getVehiculo() {
            return vehiculo;
        }

        public void setVehiculo(Vehiculos vehiculo) {
            this.vehiculo = vehiculo;
        }
}