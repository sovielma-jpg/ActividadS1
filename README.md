# SpeedFast - Sistema de Asignación de Repartos

## Descripción del Proyecto
Este proyecto implementa el sistema de gestión y asignación de repartos para la empresa **SpeedFast**. La plataforma gestiona tres tipos de servicios a domicilio, donde cada uno posee reglas de negocio y criterios de validación específicos para la asignación de repartidores.

## Tipos de Pedidos y Reglas de Negocio
* **Pedido Comida:**
  * Requiere verificación obligatoria de **mochila térmica**.
* **Pedido Encomienda:**
  * Requiere **validación de peso, dimensiones y embalaje** del paquete.
* **Pedido Express:**
  * Asigna automáticamente al repartidor **más cercano con disponibilidad inmediata**.

## Conceptos de Programación Orientada a Objetos Aplicados

* **Encapsulamiento:**
  * Atributos de la clase base definidos con acceso `private`.
  * Acceso y modificación segura mediante métodos **Getters y Setters**.

* **Herencia:**
  * Estructura jerárquica con una clase padre `Pedido` y tres subclases: `PedidoComida`, `PedidoEncomienda` y `PedidoExpress`.

* **Sobrescritura (Overriding):**
  * Uso de la anotación `@Override` para rediseñar el comportamiento del método `asignarRepartidor()` en cada subclase según su regla de negocio.

* **Sobrecarga (Overloading):**
  * Implementación de la variante `asignarRepartidor(String nombreRepartidor)` que recibe parámetros adicionales para completar el flujo de asignación.

* **Polimorfismo:**
  * Procesamiento unificado de colecciones de objetos de tipo `Pedido`, ejecutando el comportamiento específico de cada subclase en tiempo de ejecución.

SpeedFast/
├── src/ 
│   ├── Pedido.java             
│   ├── PedidoComida.java       
│   ├── PedidoEncomienda.java   
│   ├── PedidoExpress.java      
│   └── Main.java               
├── .gitignore                  
└── README.md
