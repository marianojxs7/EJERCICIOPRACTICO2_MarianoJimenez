# EJERCICIOPRACTICO2_MarianoJimenez

# Cine Luciérnaga – Gestión de cartelera, funciones y reservas

Aplicación web desarrollada para el ejercicio práctico 2 del curso **Desarrollo de Aplicaciones Web y Patrones**, de la Universidad Fidélitas.

El sistema permite consultar la cartelera de Cine Luciérnaga, visualizar las funciones disponibles y gestionar reservas de entradas. También cuenta con un módulo administrativo para gestionar películas, funciones y usuarios.

## Tecnologías utilizadas

- **Lenguaje:** Java 26.
- **Framework:** Spring Boot 4.2.0.
- **Gestión de dependencias:** Maven.
- **Base de datos:** MySQL 8.0 o superior.
- **Persistencia:** Spring Data JPA / Hibernate.
- **Seguridad:** Spring Security.
- **Vistas:** Thymeleaf.
- **Diseño:** Bootstrap.
- **IDE:** Apache NetBeans 31.

## Requisitos previos

Antes de ejecutar el proyecto, es necesario tener instalado:

1. JDK 26.
2. Apache NetBeans 31 o un IDE compatible con Maven.
3. MySQL Server 8.0 o superior.
4. MySQL Workbench (recomendado).
5. Git, para clonar y administrar el repositorio.

## Clonar el repositorio

Desde una terminal, ejecutar:

```bash
git clone URL_DEL_REPOSITORIO
```

Ingresar a la carpeta del proyecto:

```bash
cd cine-luciernaga
```

También es posible abrir directamente el proyecto desde NetBeans seleccionando la carpeta que contiene el archivo `pom.xml`.

## Configuración de la base de datos

El proyecto utiliza una base de datos MySQL llamada `cine`.

### 1. Crear la base de datos

1. Abrir MySQL Workbench.
2. Conectarse al servidor MySQL.
3. Abrir el archivo `cine.sql`, incluido en el repositorio.
4. Ejecutar el script completo.

El script crea el esquema `cine`, las tablas necesarias y algunos datos iniciales para realizar pruebas.

Las tablas principales son:

- `rol`
- `usuario`
- `pelicula`
- `funcion`
- `reserva`

### 2. Configurar la conexión

Abrir el archivo:

```text
src/main/resources/application.properties
```

Configurar los datos de conexión de acuerdo con la instalación local de MySQL:

```properties
spring.application.name=cine-luciernaga

server.port=93

spring.datasource.url=jdbc:mysql://localhost:3306/cine
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

**Importante:** sustituir `TU_PASSWORD` por la contraseña local de MySQL. No publicar contraseñas reales ni credenciales personales en GitHub.

La propiedad `spring.jpa.hibernate.ddl-auto=validate` permite comprobar que las entidades JPA coincidan con la estructura de la base de datos.

## Ejecución del proyecto

### Desde NetBeans

1. Abrir el proyecto `cine-luciernaga`.
2. Verificar que Maven haya descargado las dependencias.
3. Hacer clic derecho sobre el proyecto.
4. Seleccionar **Clean and Build**.
5. Cuando aparezca `BUILD SUCCESS`, seleccionar **Run**.
6. Esperar a que Spring Boot indique que Tomcat inició correctamente.

La aplicación se ejecuta en el puerto **93**.

### Acceso desde el navegador

```text
http://localhost:93
```

## Cuentas de prueba

El archivo `cine.sql` incluye dos cuentas iniciales para probar los diferentes roles del sistema.

| Rol | Correo electrónico | Contraseña |
|---|---|---|
| ADMIN | admin@cine.example | Cine2026! |
| USUARIO | usuario@cine.example | Cine2026! |

Las contraseñas de estas cuentas se encuentran almacenadas mediante hashes BCrypt en la base de datos.

También es posible registrar nuevos usuarios desde el formulario público de registro. Estos usuarios reciben automáticamente el rol `USUARIO`.

## Organización del proyecto

El proyecto utiliza una estructura organizada por responsabilidades:

```text
cine-luciernaga/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/cineluciernaga/cineluciernaga/
│   │   │       ├── config/
│   │   │       ├── controllers/
│   │   │       ├── domain/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       └── serviceimpl/
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   └── css/
│   │       ├── templates/
│   │       │   ├── admin/
│   │       │   ├── fragments/
│   │       │   ├── cartelera.html
│   │       │   ├── index.html
│   │       │   ├── login.html
│   │       │   ├── registro.html
│   │       │   └── reservas.html
│   │       └── application.properties
│   │
│   └── test/
│
├── cine.sql
├── pom.xml
└── README.md
```

## Funcionalidades del sistema

### Público general

- Consultar la página principal de Cine Luciérnaga.
- Visual