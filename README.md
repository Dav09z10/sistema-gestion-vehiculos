# 🚗 Sistema de Gestión y Validación de Vehículos

Aplicación web para administrar registros de vehículos y demostrar un flujo completo de desarrollo con tecnologías Java EE. Incluye operaciones CRUD, validaciones, reportes con JasperReports y envío de reportes por correo.

> 🎓 **Proyecto educativo** desarrollado como experiencia práctica de integración de tecnologías Java empresariales. Es una base funcional para seguir mejorando, especialmente en diseño visual, configuración y despliegue.

## 👨‍💻 Perfil del proyecto

- **Rol:** Desarrollador
- **Duración:** Mayo de 2025
- **Logro:** Aplicación funcional para administrar registros vehiculares, organizada en capas e integrada con persistencia, generación de reportes y correo electrónico.

## ✨ Funcionalidades

- **CRUD de vehículos:** crear, consultar, actualizar y eliminar registros.
- **Validación de datos:** revisión de campos requeridos al registrar vehículos.
- **Reportes:** plantillas `.jrxml` y reporte compilado `.jasper` con JasperReports. La exportación implementada actualmente genera archivos **PDF**, con reportes para todos los vehículos y para vehículos Mazda.
- **Envío por correo:** envía el reporte PDF adjunto a uno o varios destinatarios; se pueden separar las direcciones con punto y coma (`;`).
- **Conteo de registros:** consulta la cantidad de vehículos almacenados.

> 📊 La generación de otros formatos puede añadirse aprovechando las plantillas y el flujo de JasperReports; actualmente el código exporta PDF.

## 🧰 Tecnologías

- Java 8
- Java EE 7: JavaServer Faces (JSF / Facelets), Enterprise JavaBeans (EJB) y Java Persistence API (JPA)
- GlassFish como servidor de aplicaciones
- MySQL / MariaDB como base de datos
- JasperReports para diseño y generación de reportes
- JavaMail para el envío de correos con adjuntos
- Apache Ant y Apache NetBeans para construcción y desarrollo

## 🔄 Flujo de la aplicación

1. El usuario interactúa con las vistas JSF (`.xhtml`) para registrar, consultar o editar vehículos.
2. Los controladores JSF validan los datos y gestionan las acciones de la interfaz.
3. La fachada EJB (`VehiculosFacade`) ejecuta las operaciones de persistencia mediante JPA.
4. JPA consulta o modifica la tabla `vehiculos` en MySQL/MariaDB.
5. Para reportes, JasperReports llena la plantilla con los registros y entrega un PDF descargable o adjunto a un correo.
6. El módulo de correo permite indicar asunto, mensaje y uno o varios destinatarios separados por `;`.

## 🏗️ Estructura principal

```text
src/java/
├── ControladorBD/       # Fachada de persistencia y script SQL
├── Controladores/       # Controladores JSF para registro y CRUD
├── Entiyis/             # Entidad JPA Vehiculos
└── reporte/             # Generación de reportes y envío de correo

src/conf/persistence.xml # Unidad de persistencia JPA
web/
├── WEB-INF/             # Configuración web y recursos de GlassFish
├── *.xhtml              # Vistas JSF
├── ReporteVehiculos.jrxml
└── ReporteVehiculos.jasper
```

## ▶️ Puesta en marcha

1. Abre el proyecto en Apache NetBeans como proyecto Java con Apache Ant.
2. Crea una base de datos MySQL/MariaDB llamada `vehiculos` e importa el script [`vehiculos.sql`](src/java/ControladorBD/vehiculos.sql), que crea la tabla y contiene datos de ejemplo.
3. Configura en GlassFish el driver y el recurso JDBC/JNDI para la base de datos. Verifica que el nombre JNDI coincida con la unidad de persistencia definida en `src/conf/persistence.xml` y la configuración de `web/WEB-INF/glassfish-resources.xml`.
4. Configura el servidor GlassFish en NetBeans, compila y despliega la aplicación.
5. Abre la aplicación desde el contexto de despliegue; la página de inicio está definida en `web/WEB-INF/web.xml`.

### ✉️ Configuración de correo

Antes de probar el envío, revisa la configuración SMTP y las rutas usadas por el módulo de correo. La implementación actual contiene valores locales de desarrollo; reemplázalos por una configuración segura y rutas válidas para tu entorno. **No publiques contraseñas ni credenciales en el repositorio.**

## 🌱 Mejoras futuras

- Renovar la interfaz visual y mejorar su adaptación a dispositivos móviles.
- Incorporar exportación a formatos adicionales, como Excel o CSV.
- Externalizar credenciales y parámetros de conexión con una configuración segura.
- Reemplazar rutas de archivos locales por recursos portables y configurar el entorno de despliegue de forma reproducible.
- Ampliar las validaciones y agregar pruebas automatizadas.

---

💡 Proyecto educativo de portafolio que demuestra un flujo práctico de **JSF + Java EE + GlassFish + persistencia + reportes + correo**.
