# MoneyCalculator

## Descripción

**MoneyCalculator** es una aplicación de escritorio desarrollada en Java que permite al usuario **convertir una cantidad de dinero entre distintas divisas**. Las
divisas disponibles y los tipos de cambio se cargan dinámicamente desde un WebService, garantizando datos actualizados y una clara separación entre lógica de negocio e
infraestructura.

El proyecto está diseñado con un fuerte enfoque en Clean Code, aplicando patrones como **Command** y **MVC**, y separando completamente la interfaz gráfica del dominio
y de las fuentes de datos.

---

## Arquitectura

La aplicación se organiza en capas bien definidas:

* **application** → Implementaciones concretas (Swing, web service, mocks)
* **architecture** → Núcleo del sistema, independiente de frameworks

Esta estructura permite sustituir fácilmente la UI, el origen de los datos o los servicios externos sin afectar al dominio.

---

## Estructura del proyecto

```
software.ulpgc.moneycalculator
│
├── application
│   ├── mock
│   │   ├── Main
│   │   ├── MockCurrencyLoader
│   │   └── MockExchangeMoneyRate
│   │
│   └── sabina
│       ├── Desktop
│       ├── Main
│       └── WebService
│
├── architecture
│   ├── control
│   │   ├── Command
│   │   └── ExchangeCommand
│   │
│   ├── io
│   │   ├── CurrencyLoader
│   │   └── ExchangeRateLoader
│   │
│   ├── model
│   │   ├── Currency
│   │   ├── ExchangeRate
│   │   └── Money
│   │
│   └── ui
│       ├── CurrencyDialog
│       ├── MoneyDialog
│       └── MoneyDisplay
```

---

## Interfaz de Usuario

La interfaz gráfica está implementada con **Swing** y ofrece una experiencia sencilla e intuitiva:

* Campo para introducir la **cantidad**
* Selector de **moneda de origen**
* Selector de **moneda de destino**
* Campo de **resultado** (solo lectura)
* Botón **Calcular**

La ventana principal está implementada en la clase `Desktop`, que actúa como contenedor y punto de conexión entre la UI y los comandos de la aplicación.

---

## Capa `architecture`

### control

Implementa el **Command Pattern** para desacoplar la UI de la lógica de conversión:

* `Command` → Interfaz funcional genérica
* `ExchangeCommand` → Ejecuta la conversión de divisas

---

### model

Define el dominio del problema:

* `Money` → Representa una cantidad monetaria y su divisa
* `Currency` → Representa una divisa
* `ExchangeRate` → Representa un tipo de cambio entre dos divisas

Estas clases no dependen de Swing ni de servicios externos.

---

### io

Abstrae las fuentes de datos externas:

* `CurrencyLoader` → Carga el conjunto de divisas disponibles
* `ExchangeRateLoader` → Obtiene los tipos de cambio

Esto permite cambiar fácilmente entre un **web service real** y **implementaciones mock**.

---

### ui

Define los contratos entre la interfaz gráfica y el dominio:

* `MoneyDialog` → Proporciona el dinero de entrada
* `CurrencyDialog` → Proporciona la divisa de destino
* `MoneyDisplay` → Muestra el resultado de la conversión

La UI concreta implementa estas interfaces sin conocer la lógica de negocio.

---

## Implementación con `mocks`

El paquete `application.mock` proporciona implementaciones simuladas para:

* Carga de divisas
* Tipos de cambio

Estas implementaciones son ideales para pruebas, demostraciones y desarrollo sin dependencia de servicios externos.

---

## Web Service

La clase `WebService` encapsula el acceso al servicio web real que proporciona:

* Lista de divisas
* Tipos de cambio actualizados

El acceso está desacoplado mediante las interfaces `CurrencyLoader` y `ExchangeRateLoader`.

---

## Ejecución

### Modo prueba (Mock)

1. Ejecutar la clase `application.mock.Main`
2. Se utilizarán datos simulados

### Modo producción (Web Service)

1. Ejecutar la clase `application.sabina.Main`
2. La aplicación cargará las divisas desde el servicio web
   
---

## Características principales

* Conversión entre múltiples divisas
* Carga dinámica de monedas
* Tipos de cambio desacoplados
* Interfaz gráfica clara y sencilla
* Arquitectura limpia y extensible
* Fácil sustitución de fuentes de datos

---

## Principios, técnicas y patrones aplicados

* Clean Code
* Command Pattern
* Model–View–Controller
* Separación de responsabilidades (SRP)

