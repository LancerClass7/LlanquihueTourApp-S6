#  LlanquihueTourApp – Desarrollo Orientado a Objetos I
 
##  Autor del proyecto
 
- **Nombre completo:** Claudio Jorge Muñoz Olivares
- **Sección:** 2026_204_OL_PRY2202_24684767_PCT
- **Carrera:** Analista Programador Computacional
- **Sede:** Sede Virtual
---
 
##  Descripción general del sistema
 
**LlanquihueTourApp** es un sistema desarrollado en Java para la agencia de turismo **Llanquihue Tour**, ubicada en la Región de Los Lagos, que ofrece rutas gastronómicas, paseos lacustres y excursiones culturales. El proyecto busca digitalizar la operación de la agencia con una estructura modular, reutilizable y fácil de ampliar.
 
---
 
##  Objetivo de esta semana (Semana 6)
 
Implementar una **jerarquía de clases con herencia simple** para representar los distintos servicios turísticos de la agencia. Todos los servicios comparten información básica (nombre y duración), pero cada categoría requiere además un atributo propio.
 
Para lograrlo se aplicaron:
 
- **Herencia:** una superclase `ServicioTuristico` con los atributos comunes y tres subclases especializadas.
- **Uso de `super(...)`** en los constructores de las subclases para reutilizar el constructor de la superclase.
- **Sobrescritura de `toString()`** en cada subclase para mostrar la información completa del servicio.
- **Organización por responsabilidad** en los paquetes `model`, `data` y `ui`.
---
 
##  Estructura general del proyecto
 
```
 src/
├── model/   # Jerarquía de clases de servicios turísticos
├── data/    # GestorServicios: crea las instancias de prueba
└── ui/      # Main: ejecuta el programa y muestra los resultados
```
 
---
 
##  Clases creadas
 
### Jerarquía de herencia
 
```
ServicioTuristico            (nombre, duracionHoras)
 ├── RutaGastronomica        (+ numeroDeParadas)
 ├── PaseoLacustre           (+ tipoEmbarcacion)
 └── ExcursionCultural       (+ lugarHistorico)
```
 
### Detalle de cada clase
 
| Paquete | Clase | Rol |
|---|---|---|
| `model` | `ServicioTuristico` | Superclase. Define los atributos comunes `nombre` y `duracionHoras`, con constructor, getters, setters y `toString()`. |
| `model` | `RutaGastronomica` | Subclase. Agrega `numeroDeParadas`. Usa `super(...)` y sobrescribe `toString()`. |
| `model` | `PaseoLacustre` | Subclase. Agrega `tipoEmbarcacion`. Usa `super(...)` y sobrescribe `toString()`. |
| `model` | `ExcursionCultural` | Subclase. Agrega `lugarHistorico`. Usa `super(...)` y sobrescribe `toString()`. |
| `data` | `GestorServicios` | Crea al menos dos instancias de cada subclase y las muestra por consola. |
| `ui` | `Main` | Punto de entrada del programa. Llama a `GestorServicios`. |
 
---
 
##  Instrucciones para clonar y ejecutar el proyecto
 
1. Clona el repositorio desde GitHub:
```
git clone https://github.com/LancerClass7/LlanquihueTourApp-S6.git
```
 
2. Abre el proyecto en IntelliJ IDEA.
3. Ejecuta la clase `Main.java` desde el paquete `ui`.
4. Revisa la salida en consola: se muestran, agrupados por categoría, dos servicios de cada tipo.
### Ejemplo de salida
 
```
--- RUTAS GASTRONOMICAS ---
RutaGastronomica{nombre = Sabores de Frutillar y Kuchen Tradicional, duracionHoras = 5.7, numeroDeParadas = 5}
RutaGastronomica{nombre = Ruta del Salmon y Curanto en Angelmo, duracionHoras = 6.2, numeroDeParadas = 4}
 
--- PASEOS LACUSTRES ---
PaseoLacustre{nombre = Navegacion Lago Todos los Santos, duracionHoras = 5.2, tipoEmbarcacion = Catamaran}
PaseoLacustre{nombre = Travesia Bahia de Puerto Varas, duracionHoras = 2.3, tipoEmbarcacion = Lancha Techada}
 
--- EXCURSIONES CULTURALES ---
ExcursionCultural{nombre = Circuito Colonizacion Alemana, duracionHoras = 5.0, lugarHistorico = Museo Colonial Aleman}
ExcursionCultural{nombre = Patrimonio Jesuita e Iglesias Chiloe Continental, duracionHoras = 7.0, lugarHistorico = Monumento Monte Verde}
```
 
---
 
**Repositorio GitHub:** https://github.com/LancerClass7/LlanquihueTourApp-S6

**Fecha de entrega:** 28-11-2026
 
---
 
© Duoc UC | Escuela de Informática y Telecomunicaciones
