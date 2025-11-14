# API REST - Gestión de Películas y Personajes

API RESTful desarrollada con Spring Boot para la gestión completa de películas/series y sus personajes asociados. Proporciona endpoints para operaciones CRUD sobre ambas entidades.

## Descripción

Backend desarrollado como parte de la prueba técnica Full Stack. Proporciona servicios REST para:

- **Gestión de Películas**: CRUD completo de películas y series
- **Gestión de Personajes**: CRUD completo de personajes con búsqueda por ID e identificación
- **Documentación Automática**: Swagger UI integrado para pruebas interactivas
- **Validación de Datos**: Validaciones automáticas con Bean Validation
- **Mapeo de DTOs**: Conversión automática entre entidades y DTOs con MapStruct

## Requisitos Previos

- **Java**: 21 (JDK 21)
- **Maven**: 3.6 o superior
- **MySQL**: 8.0 (contenedor Docker configurado)
- **Base de Datos**: `personajes_db` (ver repositorio de base de datos)

## Tecnologías Utilizadas

- **Spring Boot** 4.0.0-SNAPSHOT
- **Spring Web MVC** - REST Controllers
- **Spring Data JPA** - Persistencia y repositorios
- **MySQL Connector** 8.0.33
- **Lombok** 1.18.42 - Reducción de código boilerplate
- **MapStruct** 1.6.3 - Mapeo de objetos
- **SpringDoc OpenAPI** 2.7.0 - Documentación Swagger
- **Bean Validation** 4.0.0-M3 - Validaciones

## Instalación

1. **Clonar el repositorio**
```bash
git clone <url-del-repositorio>
cd prueba
```

2. **Verificar configuración de base de datos**

Asegúrate de que el contenedor MySQL esté ejecutándose y la base de datos `personajes_db` esté creada.

3. **Compilar el proyecto**
```bash
mvn clean install
```

## Ejecución

### Modo Desarrollo

```bash
mvn spring-boot:run
```

La API estará disponible en: [http://localhost:8080](http://localhost:8080)

### Generar archivo WAR

```bash
mvn clean package
```

El archivo WAR se generará en `target/prueba-0.0.1-SNAPSHOT.war`

## Configuración de Base de Datos

El archivo `application.properties` contiene la configuración de conexión:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/personajes_db
spring.datasource.username=personajes_user
spring.datasource.password=user_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

### Credenciales de Base de Datos
- **Host**: localhost
- **Puerto**: 3306
- **Base de datos**: personajes_db
- **Usuario**: personajes_user
- **Contraseña**: user_password

## Endpoints de la API

### Personajes

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/personajes` | Obtener todos los personajes |
| GET | `/api/personajes/{id}` | Obtener personaje por ID |
| GET | `/api/personajes/identificacion/{identificacion}` | Obtener personaje por identificación |
| POST | `/api/personajes` | Crear un nuevo personaje |
| PUT | `/api/personajes/{id}` | Actualizar un personaje existente |
| DELETE | `/api/personajes/{id}` | Eliminar un personaje |

### Películas

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/peliculas` | Obtener todas las películas |
| POST | `/api/peliculas` | Crear una nueva película |
| PUT | `/api/peliculas/{id}` | Actualizar una película existente |
| DELETE | `/api/peliculas/{id}` | Eliminar una película |

##  Documentación Swagger

La API incluye documentación interactiva con Swagger UI:

**URL**: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

Desde Swagger puedes:
- Ver todos los endpoints disponibles
- Probar las operaciones directamente
- Ver los modelos de datos (DTOs)
- Revisar los códigos de respuesta

## Estructura del Proyecto

```
prueba/
├── src/
│   ├── main/
│   │   ├── java/com/fonyou/prueba/
│   │   │   ├── config/          # Configuraciones
│   │   │   ├── controller/      # Controladores REST
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── entity/          # Entidades JPA
│   │   │   ├── exception/       # Manejo de excepciones
│   │   │   ├── repository/      # Repositorios JPA
│   │   │   ├── services/        # Lógica de negocio
│   │   │   ├── utils/           # Utilidades
│   │   │   ├── PruebaApplication.java
│   │   │   └── ServletInitializer.java
│   │   └── resources/
│   │       ├── static/          # Recursos estáticos
│   │       ├── templates/       # Plantillas
│   │       └── application.properties
├── target/                      # Archivos compilados
├── pom.xml                      # Configuración Maven
└── README.md
```

## Arquitectura

El proyecto sigue una arquitectura en capas:

```
Controller → Service → Repository → Database
     ↓          ↓
    DTO      Entity
```

- **Controller**: Maneja las peticiones HTTP
- **Service**: Contiene la lógica de negocio
- **Repository**: Acceso a datos con JPA
- **DTO**: Transferencia de datos entre capas
- **Entity**: Entidades mapeadas a tablas de BD


## Comandos Maven Útiles

| Comando | Descripción |
|---------|-------------|
| `mvn clean` | Limpia el directorio target |
| `mvn compile` | Compila el código fuente |
| `mvn test` | Ejecuta los tests |
| `mvn package` | Genera el archivo WAR |
| `mvn spring-boot:run` | Ejecuta la aplicación |
| `mvn clean install` | Limpia, compila, testea e instala |

## Validaciones

La API incluye validaciones automáticas usando Bean Validation:

- Campos requeridos
- Formatos de datos
- Longitudes máximas
- Restricciones de negocio

Las validaciones se aplican automáticamente en los DTOs y retornan mensajes de error descriptivos.


##  Solución de Problemas

### Puerto 8080 ocupado
```bash
# Cambiar el puerto en application.properties
server.port=8081
```
*Si se cambia elpuerto es necesario cambiarlo en el front : )*

### Errores de compilación de Lombok/MapStruct
```bash
# Limpiar y recompilar
mvn clean install -U
```

### Error de dependencias Maven
```bash
# Forzar actualización de dependencias
mvn clean install -U

# O eliminar caché local
rm -rf ~/.m2/repository
mvn clean install
```

## Dependencias Principales

- **spring-boot-starter-webmvc**: Framework MVC para REST APIs
- **spring-boot-starter-data-jpa**: ORM y repositorios
- **spring-boot-starter-validation**: Validaciones Bean Validation
- **mysql-connector-java**: Driver MySQL
- **lombok**: Anotaciones para reducir boilerplate
- **mapstruct**: Mapeo automático de objetos
- **springdoc-openapi**: Documentación Swagger

## Notas Importantes

- El proyecto usa **Java 21**, asegúrate de tener la versión correcta instalada
- La aplicación se empaqueta como **WAR** para despliegue en servidores de aplicaciones
- **No requiere variables de entorno**, la configuración está en `application.properties`
- Los logs se muestran en consola durante la ejecución

## Despliegue

### Despliegue local
```bash
java -jar target/prueba-0.0.1-SNAPSHOT.war
```

### Despliegue en Tomcat
1. Copiar el archivo WAR a `tomcat/webapps/`
2. Reiniciar Tomcat
3. Acceder a `http://localhost:8080/prueba`


---
## Prueba Técnica