# SistemaVenta

Sistema de Gestión de Ventas desarrollado en Java con Swing y MySQL.

## Descripción

SistemaVenta es una aplicación de escritorio diseñada para gestionar el proceso de ventas de un negocio. Permite administrar clientes, proveedores, productos, realizar ventas y generar reportes.

## Características

- **Gestión de Clientes:** Registro, edición y listado de clientes.
- **Gestión de Proveedores:** Administración de información de proveedores.
- **Gestión de Productos:** Inventario de productos con stock y precios.
- **Ventas:** Procesamiento de ventas y generación de comprobantes.
- **Reportes:** Visualización de historial de ventas y reportes gráficos.
- **Usuarios:** Gestión de usuarios y roles (Administrador/Vendedor).
- **Configuración:** Datos de la empresa.

## Tecnologías Utilizadas

- **Lenguaje:** Java 8+
- **Interfaz Gráfica:** Java Swing
- **Base de Datos:** MySQL / MariaDB
- **Gestión de Dependencias/Construcción:** Apache Ant
- **Librerías Adicionales:**
  - iTextPDF (Generación de PDF)
  - JFreeChart (Gráficos)
  - JCalendar (Calendario)
  - POI (Excel)

## Requisitos Previos

- Java Development Kit (JDK) 8 o superior.
- MySQL Server o MariaDB.
- Un IDE compatible con proyectos Ant (NetBeans, IntelliJ IDEA, Eclipse).

## Instalación y Configuración

1. **Clonar el repositorio:**

   ```bash
   git clone <URL_DEL_REPOSITORIO>
   ```

2. **Configurar la Base de Datos:**
   - Asegúrese de tener MySQL/MariaDB ejecutándose.
   - Importe el archivo `sistemaventa.sql` ubicado en la raíz del proyecto.
   - Esto creará la base de datos `sistemaventa` y las tablas necesarias.

3. **Configurar Conexión:**
   - Verifique la configuración de conexión en `src/Modelo/Conexion.java`.
   - Por defecto utiliza:
     - URL: `jdbc:mysql://localhost:3306/sistemaventa`
     - Usuario: `root`
     - Contraseña: `` (vacía)
   - Modifique estos valores si su configuración de base de datos es diferente.

4. **Ejecutar la Aplicación:**
   - Abra el proyecto en su IDE.
   - Ejecute la clase principal `sistemaventa.SistemaVenta`.

## Uso

### Credenciales por Defecto

Para ingresar al sistema por primera vez, utilice las siguientes credenciales de administrador:

- **Correo:** `admin@hotmail.com`
- **Contraseña:** `123456`

También existen otros usuarios de prueba en la base de datos, o puede registrar nuevos usuarios desde el panel de administración.
