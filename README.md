
# 🚀 CRUD User - Spring Boot REST API

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.1-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.6+-blue.svg)](https://maven.apache.org/)
[![JaCoCo](https://img.shields.io/badge/JaCoCo-0.8.8-yellow.svg)](https://www.jacoco.org/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

> **RESTful API para gestión de usuarios** desarrollada con Spring Boot, aplicando principios de Clean Code, SOLID y mejores prácticas de desarrollo de software.

## 📋 Tabla de Contenidos

- [Características](#-características)
- [Tecnologías](#-tecnologías)
- [Instalación](#-instalación)
- [API Endpoints](#-api-endpoints)
- [Arquitectura](#-arquitectura)
- [Testing](#-testing)
- [Refactorización](#-refactorización-realizada)
- [Contribuir](#-contribuir)
- [Licencia](#-licencia)

## ✨ Características

- ✅ **CRUD completo** de usuarios (Create, Read, Update, Delete)
- ✅ **Validaciones robustas** con Bean Validation
- ✅ **Manejo centralizado de errores** con @RestControllerAdvice
- ✅ **Arquitectura en capas** (Controller → Service → Repository)
- ✅ **Thread-safe** operations con ConcurrentHashMap
- ✅ **Respuestas estandarizadas** con DTOs
- ✅ **Logging estructurado** con SLF4J
- ✅ **Cobertura de pruebas** con JaCoCo
- ✅ **Clean Code** y principios SOLID aplicados

## 🛠 Tecnologías

| Tecnología | Versión | Uso |
|------------|---------|-----|
| **Java** | 17 | Lenguaje base |
| **Spring Boot** | 3.3.1 | Framework principal |
| **Maven** | 3.6+ | Gestión de dependencias |
| **JUnit 5** | 5.10.2 | Testing framework |
| **Mockito** | 5.7.0 | Mocking para pruebas |
| **JaCoCo** | 0.8.8 | Cobertura de código |
| **Lombok** | 1.18.30 | Reducción boilerplate |
| **Bean Validation** | 3.0.2 | Validaciones declarativas |

## 🚀 Instalación

### Prerrequisitos
- Java 17+
- Maven 3.6+
- IDE (IntelliJ IDEA, Eclipse, VS Code)

### Clonar y Ejecutar
```bash
# Clonar el repositorio
git clone https://github.com/ValeryChumpitaz/crud-user-spring-boot.git
cd crud-user-spring-boot

# Compilar el proyecto
mvn clean compile

# Ejecutar tests con cobertura
mvn clean test

# Ejecutar la aplicación
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## 📡 API Endpoints

### Usuarios

| Método | Endpoint | Descripción | Request Body |
|--------|----------|-------------|--------------|
| `GET` | `/api/v1/users` | Obtener todos los usuarios | - |
| `POST` | `/api/v1/users` | Crear un nuevo usuario | [CreateUserRequest](#createuserrequest) |
| `GET` | `/api/v1/users/{id}` | Obtener usuario por ID | - |
| `DELETE` | `/api/v1/users/{id}` | Eliminar usuario | - |
| `GET` | `/api/v1/users/statistics` | Obtener estadísticas | - |

### Ejemplos de Uso

#### Crear Usuario
```bash
curl -X POST http://localhost:8080/api/v1/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Juan Pérez",
    "email": "juan@example.com",
    "age": 30
  }'
```

#### Obtener Todos los Usuarios
```bash
curl -X GET http://localhost:8080/api/v1/users
```

#### Respuesta Ejemplo
```json
{
  "message": "Usuarios obtenidos exitosamente",
  "data": [
    {
      "id": "uuid-123",
      "name": "Juan Pérez",
      "email": "juan@example.com",
      "age": 30
    }
  ],
  "status": 200
}
```

## 🏗 Arquitectura

```
src/main/java/pe/edu/vallegrande/quality/
├── 📁 constants/           # Constantes de la aplicación
├── 📁 controller/          # Controladores REST
├── 📁 dto/                 # Data Transfer Objects
├── 📁 exception/           # Manejo de excepciones
├── 📁 model/              # Entidades del dominio
├── 📁 repository/         # Capa de acceso a datos
└── 📁 service/            # Lógica de negocio
```

### Principios Aplicados
- **Single Responsibility Principle** (SRP)
- **Dependency Inversion Principle** (DIP)
- **Clean Code** practices
- **RESTful** API design
- **Error Handling** centralizado

## 🧪 Testing

### Ejecutar Pruebas
```bash
# Ejecutar todas las pruebas
mvn test

# Ejecutar con cobertura JaCoCo
mvn clean test jacoco:report

# Ver reporte de cobertura
open target/site/jacoco/index.html
```

### Estadísticas de Pruebas
- 📊 **Total**: 28 pruebas
- ✅ **Exitosas**: 28 (100%)
- ❌ **Fallidas**: 0
- ⚠️ **Errores**: 0

### Cobertura por Componente
- **Controllers**: 100% líneas cubiertas
- **Services**: 100% líneas cubiertas  
- **Repositories**: 100% líneas cubiertas
- **Exception Handlers**: 100% líneas cubiertas

## 🔄 Refactorización Realizada

Este proyecto es el resultado de una **refactorización completa** aplicando buenas prácticas:

### Antes vs Después

#### ❌ Problemas Identificados
- Campos públicos sin encapsulación
- Inyección manual de dependencias
- Nombres de métodos poco descriptivos (a, b)
- Manejo de errores con printStackTrace()
- Valores mágicos hardcodeados
- Duplicación de código
- Validaciones repetidas en múltiples capas

#### ✅ Soluciones Implementadas
- **Encapsulación completa** con Lombok
- **Inyección por constructor** con Spring
- **Nombres descriptivos** y rutas RESTful
- **Manejo centralizado** con @RestControllerAdvice
- **Constantes centralizadas** en ApplicationConstants
- **Métodos únicos reutilizables**
- **Validaciones declarativas** con Bean Validation

> 📄 **Ver detalles completos**: [corregido.md](./corregido.md)

## 🤝 Contribuir

¡Las contribuciones son bienvenidas! Por favor:

1. Fork el proyecto
2. Crea una rama feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

### Estándares de Código
- Seguir principios de **Clean Code**
- Mantener cobertura de pruebas **>90%**
- Documentar cambios importantes
- Usar **conventional commits**

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo [LICENSE](LICENSE) para detalles.

## 📞 Contacto

**Valery Chumpitaz** - [@ValeryChumpitaz](https://github.com/ValeryChumpitaz)

🔗 **Link del Proyecto**: [https://github.com/ValeryChumpitaz/crud-user-spring-boot](https://github.com/ValeryChumpitaz/crud-user-spring-boot)

---

⭐ **¡Dale una estrella si este proyecto te ayudó!**
