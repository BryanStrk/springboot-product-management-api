# 🚀 Spring Boot Product Management API

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-brightgreen)
![Maven](https://img.shields.io/badge/Maven-Build-blue)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

---

## 📌 Descripción

Proyecto backend desarrollado con **Spring Boot** para la gestión de productos.
Incluye una arquitectura en capas combinando:

* 🧠 **MVC tradicional (Thymeleaf)**
* 🌐 **API REST**
* 🗄️ **Persistencia con JPA**

Este proyecto está orientado a **aprendizaje y portfolio**, demostrando buenas prácticas en backend Java.

---

## 🛠️ Tecnologías utilizadas

| Tecnología      | Descripción             |
| --------------- | ----------------------- |
| Java 21         | Lenguaje principal      |
| Spring Boot     | Framework backend       |
| Spring Data JPA | Acceso a datos          |
| Maven           | Gestión de dependencias |
| Thymeleaf       | Renderizado de vistas   |
| HTML/CSS        | Interfaz básica         |
| Tomcat          | Servidor embebido       |

---

## 🧱 Arquitectura del proyecto

Estructura basada en **arquitectura en capas**:

```
src/main/java/
└── productosweb
    ├── controller         → Controladores MVC
    ├── restcontroller     → API REST
    ├── modelo
    │   ├── dao            → Lógica de acceso a datos
    │   ├── entidades      → Entidades JPA
    │   └── repository     → Repositorios Spring Data
    └── pruebas            → Clases de prueba

src/main/resources/
├── static                 → Recursos estáticos
└── templates              → Vistas Thymeleaf
```

---

## ⚙️ Instalación y configuración

### 1️⃣ Clonar repositorio

```bash
git clone https://github.com/BryanStrk/springboot-product-management-api.git
cd springboot-product-management-api
```

---

### 2️⃣ Ejecutar el proyecto

#### Opción A: Desde terminal

```bash
mvn spring-boot:run
```

#### Opción B: Desde IDE (recomendado)

* Abrir con **Spring Tools / IntelliJ**
* Ejecutar clase `Application.java`

---

## ▶️ Uso

Una vez iniciado el servidor:

👉 Accede en tu navegador:

```
http://localhost:8080/
```

### Funcionalidades disponibles:

* 📋 Listado de productos
* ➕ Crear producto
* ✏️ Editar producto
* ❌ Eliminar producto

---

## 🔌 API REST (ejemplo)

El proyecto también incluye endpoints REST (según implementación):

```
GET     /api/productos
POST    /api/productos
PUT     /api/productos/{id}
DELETE  /api/productos/{id}
```

---

## ⭐ Funcionalidades principales

* ✔ Arquitectura MVC + REST
* ✔ Integración con JPA
* ✔ Separación por capas
* ✔ Código estructurado y mantenible
* ✔ Preparado para escalar a frontend moderno

---

## 🚧 Roadmap (Mejoras futuras)

* 🔐 Autenticación con JWT
* 🔎 Filtros y búsqueda avanzada
* 📄 Paginación de resultados
* 🌐 Integración con Angular / React
* 🐳 Dockerización del proyecto
* 📊 Logging y monitorización

---

## 🤝 Contribuciones

Las contribuciones son bienvenidas 🚀

1. Haz un fork del proyecto
2. Crea una rama:

```bash
git checkout -b feature/nueva-funcionalidad
```

3. Haz commit:

```bash
git commit -m "Añadir nueva funcionalidad"
```

4. Haz push:

```bash
git push origin feature/nueva-funcionalidad
```

5. Abre un Pull Request

---

## 📄 Licencia

Este proyecto está bajo la licencia **MIT**.

---

## 👨‍💻 Autor

**Bryan**
Desarrollador Full Stack 🚀

---

## ⭐ Si te gusta el proyecto

No olvides darle una ⭐ en GitHub 🙌

---
