# Sistema de Gestión de Servicios de Telefonía

## 📌 Descripción

Este proyecto es una aplicación de escritorio desarrollada en Java cuyo objetivo es gestionar clientes, servicios y trabajos dentro de un sistema de telefonía.

La aplicación permite llevar un registro de los trabajos realizados, asociando cada trabajo a un cliente y a uno o varios servicios, junto con información adicional como fecha, costo y estado.

Este proyecto no está orientado a uso comercial, sino que forma parte de un proceso de aprendizaje en tecnologías como Java, JPA y bases de datos.

---

## 🎯 Objetivo del proyecto

El objetivo principal es aprender y aplicar conceptos de:

* Programación en Java
* Persistencia con JPA (Hibernate)
* Bases de datos relacionales (MySQL)
* Arquitectura básica en capas (vista, lógica y persistencia)

El proyecto se irá modificando y mejorando progresivamente a medida que se incorporen nuevos conocimientos.

---

## ⚙️ Tecnologías utilizadas

* Java
* Swing (interfaz gráfica de escritorio)
* JPA (Jakarta Persistence API)
* Hibernate
* MySQL
* Git

---

## 🧱 Estructura del proyecto

Actualmente el proyecto está organizado en tres capas principales:

* **Vista (igu)**
  Interfaces gráficas desarrolladas con Swing.

* **Lógica (logic)**
  Contiene las entidades del sistema:

  * Cliente
  * Servicio
  * Trabajo

* **Persistencia (controller)**
  Manejo de la base de datos mediante:

  * Controlador de persistencia general
  * Controladores específicos por entidad (Cliente, Servicio, Trabajo)

---

## 🚀 Funcionalidades actuales

* Gestión de clientes (alta, modificación, eliminación)
* Búsqueda de clientes por nombre
* Registro de trabajos asociados a clientes
* Asociación de servicios a trabajos
* Persistencia de datos en MySQL mediante JPA
* Uso de relaciones:

  * ManyToOne (Trabajo → Cliente)
  * ManyToMany (Trabajo ↔ Servicio)

---

## 🛠️ Ejecución del proyecto

1. Clonar el repositorio:
   git clone <URL_DEL_REPO>

2. Crear una base de datos en MySQL llamada:
   telefonia

3. Configurar credenciales en el archivo:
   META-INF/persistence.xml

4. Ejecutar la aplicación desde el IDE

---

## 📌 Estado actual

El proyecto se encuentra en desarrollo activo.

Actualmente se está trabajando en:

* Reestructuración del código
* Mejora de la arquitectura
* Corrección de errores en la interacción entre capas
* Mejoras en la interfaz gráfica

---

## 🔄 Próximas mejoras

* Refactorización de la capa de persistencia
* Mejor organización del patrón MVC
* Validaciones de datos en la interfaz
* Mejora en la gestión de relaciones entre entidades

---

## 👨‍💻 Autor

Proyecto desarrollado con fines de aprendizaje.
