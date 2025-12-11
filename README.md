# 🏛️ Vintage BookStore - Plataforma E-Commerce Fullstack

![Java](https://img.shields.io/badge/Java-17%2B-orange) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green) ![MongoDB](https://img.shields.io/badge/MongoDB-Database-forestgreen) ![JWT](https://img.shields.io/badge/Security-JWT-red)

> Una solución robusta de comercio electrónico para la gestión y venta de libros, con una arquitectura desacoplada (Backend RESTful + Frontend React), seguridad avanzada y gestión de inventario integrada con APIs externas.

---

## 📋 Tabla de Contenidos
1. [Arquitectura del Proyecto](#-arquitectura-del-proyecto)
2. [Características Técnicas](#-características-técnicas)
3. [Módulos del Sistema](#-módulos-del-sistema)
4. [Modelo de Datos (NoSQL)](#-modelo-de-datos)
5. [Instalación y Despliegue](#-instalación-y-despliegue)
6. [Documentación API](#-documentación-api)

---

## 🏗️ Arquitectura del Proyecto

El sistema sigue una arquitectura en capas (**Controller, Service, Repository, Model**) respetando los principios SOLID y la inyección de dependencias de Spring.

* **Backend:** Spring Boot 3 (API REST).
* **Base de Datos:** MongoDB (Persistencia NoSQL para escalabilidad).
* **Seguridad:** Spring Security + JWT (Stateless Authentication).
* **[Frontend:](https://github.com/tu-usuario/bookstore-frontend)** React + Vite + Context API (Gestión de estado global).
* **Integración:** Consumo de APIs externas (Gutendex/Google Books) para poblar el catálogo.

---

## 🚀 Características Técnicas

### 🔐 Seguridad Avanzada (JWT)
* Implementación personalizada de **`JwtService`**.
* Inyección de **Claims personalizados** (Usuario, ID, Roles) dentro del token para minimizar consultas a BD.
* Protección de endpoints mediante anotaciones `@PreAuthorize("hasAuthority('ADMIN')")`.
* Cifrado de contraseñas con `BCryptPasswordEncoder`.

### 🛒 Lógica de Negocio Compleja
* **Carrito Persistente:** El carrito se guarda en la base de datos, no en sesión ni localStorage, permitiendo persistencia entre dispositivos.
* **Validación de Stock:** Control atómico de inventario antes de confirmar cualquier orden.
* **Flujo de Checkout de 3 Pasos:**
    1.  Captura de Datos de Envío (DTOs validados).
    2.  Generación de Orden "Pendiente" (Ticket de compra).
    3.  Confirmación de Pago o Cancelación.

### ⚙️ Gestión Administrativa
* **Dashboard Interactivo:** Métricas en tiempo real de usuarios y catálogo.
* **API Gateway Interno:** Buscador integrado para importar libros desde APIs públicas directamente a la base de datos local.
* **Moderación de Usuarios:** Sistema de Baneo/Bloqueo de cuentas ("Soft Delete" lógico o bloqueo de acceso).

---

## 📦 Módulos del Sistema

### 1. Autenticación (`/auth`)
* Registro de Clientes con validación de duplicados.
* Login con devolución de Token Bearer.

### 2. Catálogo (`/libros`)
* Listado público con paginación.
* Filtrado por Título, Autor, Categoría e Idioma.
* Vista de detalles enriquecida.

### 3. Carrito de Compras (`/carrito`)
* Lógica inteligente: *Si el usuario no tiene carrito, se crea uno al vuelo.*
* Endpoints para: Agregar Item, Actualizar Cantidad (+/-), Eliminar Item, Vaciar Carrito.
* Cálculo automático de totales en el backend.

### 4. Órdenes (`/ordenes`)
* Conversión de `Carrito` -> `Orden`.
* Historial de pedidos para el usuario (`MyOrders`).
* Estados: **PENDIENTE** ➝ **PAGADO** o **CANCELADO**.
* Ticket visual de confirmación antes del pago.

### 5. Panel Admin (`/admin`)
* Gestión CRUD de Libros (Editar precio/stock, Desactivar lógica).
* Gestión de Usuarios (Ver historial, Banear).
* Registro de nuevos Administradores.

---

## 💾 Modelo de Datos (MongoDB)

El proyecto utiliza las siguientes colecciones principales:

| Colección | Descripción |
| :--- | :--- |
| **`usuarios`** | Almacena credenciales, roles (`ADMIN`, `CLIENTE`), estado (Activo/Baneado) y datos personales. |
| **`libros`** | Catálogo principal. Incluye metadatos, stock, precio, imágenes y estado (visible/oculto). |
| **`carritos`** | Vinculado al `usuarioID`. Contiene una lista de `ItemsCarrito` y el cálculo total temporal. |
| **`ordenes`** | Historial inmutable de compras. Contiene la "foto" de los productos comprados, dirección de envío y estado del pago. |

---

## 🛠️ Instalación y Despliegue

### Requisitos
* Java 17+
* Maven
* Node.js & npm (para el Frontend)
* MongoDB (Local o Atlas)

### 1. Configuración del Backend
Navega a `src/main/resources/application.properties` y configura tus variables:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/bookstore_db
jwt.secret=TU_CLAVE_SECRETA
server.port=8080
```

Ejecuta el servicio:
```bash
./mvnw spring-boot:run
```

### 2. Configuración del Frontend
Navega a la carpeta del cliente e instala las dependencias:

```bash
npm install
npm run dev
```
*El frontend espera que el backend corra en `http://localhost:8080`.*

---

## 📚 Documentación API (Swagger)

El proyecto incluye documentación interactiva con **OpenAPI 3**.
Una vez iniciada la aplicación, visita:

👉 **[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)**

Allí podrás probar todos los endpoints (`POST`, `GET`, `PUT`, `DELETE`) directamente y ver los esquemas de los DTOs (`DatosRegistroUsuario`, `DatosDireccion`, etc.).

---

## 🤝 Autor

Desarrollado por **Johan Sebastián Leal Méndez**.

* Ingeniero de Sistemas (en formación).