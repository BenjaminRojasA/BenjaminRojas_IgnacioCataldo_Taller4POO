# 🎓 AcademiCore | Sistema de Gestión de Certificaciones (Taller 04 POO)

## 📝 Descripción del Proyecto

**AcademiCore** es un sistema académico integral desarrollado para la Universidad Católica del Norte (UCN) Coquimbo, con el objetivo de **digitalizar y automatizar la gestión de Certificaciones Profesionales** en Tecnología.

El sistema proporciona:
* **Transparencia:** Los estudiantes ven en tiempo real su progreso, requisitos pendientes y proyección de completación.
* **Eficiencia:** Los coordinadores acceden a dashboards analíticos que identifican patrones de rendimiento y asignaturas críticas.
* **Automatización:** Generación instantánea de certificados oficiales cuando se cumplen los requisitos académicos.

El desarrollo cumple estrictamente con los requisitos técnicos de POO, arquitectura de 3 capas, e implementación de patrones de diseño.

---

## 👥 Integrantes

| Integrante | RUT | Carrera | GitHub |
| :--- | :--- | :--- | :--- |
| **Benjamín Rojas** | 22.086.016-7 | ICCI | [@[GitHub username]](https://github.com/[GitHub username]) |
| **Ignacio Cataldo** | 21.944.808-2 | ICCI | [@ignaciocataldo](https://github.com/ignaciocataldo) |

### Referentes Académicos

| Rol | Nombre |
| :--- | :--- |
| **Docentes** | Alejandro Paolini Godoy, Cristhian Rabi Reyes |
| **Ayudantes** | Daniel Durán García, Nicolás Rojas Bustos |

---

## 🎯 Patrones de Diseño Implementados

Este proyecto implementa los **cuatro patrones de diseño obligatorios**:

1.  **Singleton:** Aplicado para la clase de gestión central del sistema (`SistemaImp`), garantizando una única instancia global.
2.  **Factory Method:** Utilizado para la creación de diferentes tipos de objetos, como usuarios (Administrador, Coordinador) o entidades de certificación.
3.  **Strategy:** Implementado para definir algoritmos intercambiables (e.g., para cálculos o validaciones).
4.  **Visitor:** Utilizado para realizar operaciones sobre los objetos del dominio (e.g., generar el perfil completo del estudiante o el certificado oficial) sin modificar sus clases.

---

## 🛠️ Estructura del Proyecto (Paquetes y Clases Principales)

El proyecto sigue una **arquitectura de 3 capas** (dominio, lógica, presentación) y se organiza en paquetes que reflejan los patrones de diseño:

* **`Dominio` (o similar):** Clases base del negocio.
* **`Logica` (o `Sistema`):** Implementación del Singleton (`SistemaImp`) y lógica de negocio.
* **`Presentacion` (o `GUI`):** Implementación de la **Interfaz Gráfica completa** utilizando Java Swing, Java AWT, y Java FX.
* **`Factory`:** Clases para la creación controlada de objetos.
* **`Estrategia`:** Interfaz y clases concretas del patrón Strategy.
* **`Visitador`:** Interfaz y clases concretas del patrón Visitor.

---

## 🚀 Instrucciones de Ejecución

1.  **Clonar el Repositorio:**
    ```bash
    git clone
