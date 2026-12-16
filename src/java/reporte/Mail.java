package reporte;

import ControladorBD.VehiculosFacade;
import Entiyis.Vehiculos;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.mail.*;
import javax.mail.internet.*;
import java.io.File;
import java.util.*;

@ManagedBean(name = "mail")
@ViewScoped
public class Mail {

    @EJB
    private VehiculosFacade vehiculosFacade;

    private String correoDestino;
    private String asunto;
    private String mensaje;
    
 
    public String getCorreoDestino() {
        return correoDestino;
    }

    public void setCorreoDestino(String correoDestino) {
        this.correoDestino = correoDestino;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public void enviarReportePorCorreo() {
        try {
 
            String rutaReporte = "C:/Users/ticor/OneDrive/Documentos/Librerias Mial/ReporteVehiculos.jasper";
            List<Vehiculos> lista = vehiculosFacade.findAll();
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(lista);
            JasperPrint jasperPrint = JasperFillManager.fillReport(rutaReporte, new HashMap<>(), dataSource);
            String rutaPDF = "C:/Users/ticor/OneDrive/Documentos/Librerias Mial/ReporteVehiculos.pdf";
            JasperExportManager.exportReportToPdfFile(jasperPrint, rutaPDF);
            enviarCorreoConAdjunto(correoDestino, asunto, mensaje, rutaPDF);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Correo enviado correctamente con el reporte adjunto."));

        } catch (Exception e) {
            e.printStackTrace();
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Error al generar o enviar el reporte: " + e.getMessage()));
        }
    }

    private void enviarCorreoConAdjunto(String destinatario, String asunto, String cuerpo, String rutaAdjunto) throws Exception {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", requiredEnvironmentVariable("MAIL_SMTP_HOST"));

        String puerto = requiredEnvironmentVariable("MAIL_SMTP_PORT");
        try {
            int numeroPuerto = Integer.parseInt(puerto);
            if (numeroPuerto < 1 || numeroPuerto > 65535) {
                throw new IllegalStateException("MAIL_SMTP_PORT must be between 1 and 65535.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalStateException("MAIL_SMTP_PORT must be a valid port number.", e);
        }
        props.put("mail.smtp.port", puerto);

        final String correoEmisor = requiredEnvironmentVariable("MAIL_SMTP_USERNAME");
        final String claveEmisor = requiredEnvironmentVariable("MAIL_SMTP_PASSWORD");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(correoEmisor, claveEmisor);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(correoEmisor));

        String[] listaDestinatarios = destinatario.split(";");
        InternetAddress[] direcciones = new InternetAddress[listaDestinatarios.length];
        for (int i = 0; i < listaDestinatarios.length; i++) {
            direcciones[i] = new InternetAddress(listaDestinatarios[i].trim());
        }
        message.setRecipients(Message.RecipientType.TO, direcciones);

        message.setSubject(asunto);

        MimeBodyPart textoParte = new MimeBodyPart();
        textoParte.setText(cuerpo);

        MimeBodyPart adjuntoParte = new MimeBodyPart();
        DataSource fuente = new FileDataSource(rutaAdjunto);
        adjuntoParte.setDataHandler(new DataHandler(fuente));
        adjuntoParte.setFileName(new File(rutaAdjunto).getName());

        Multipart multipart = new MimeMultipart();
        multipart.addBodyPart(textoParte);
        multipart.addBodyPart(adjuntoParte);

        message.setContent(multipart);

        Transport.send(message);
    }

    private String requiredEnvironmentVariable(String name) {
        String value = System.getenv(name);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("Required environment variable is not configured: " + name);
        }
        return value.trim();
    }

}
