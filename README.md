# Ejercicio opcional Cine

## Descripción
En este ejercicio crearemos un proyecto basado en programación orientada a objetos donde tendremos dos proyecciones: una normal y una en 3D. También habrá una opción de hacerlo de mañana o de tarde. Los asientos los guardaremos en un array y después mostraremos la distribución de la sala.

## ¿Cómo funciona?
Hay varias clases, cada una con una función específica. Iré resumiendo cada una:

### Clase Proyeccion
Es una clase abstracta que será usada por otras subclases.
* Tiene las variables `titulo`, `precio` y `horario`.
* También cuenta con una **variable estática** que es el array de asientos que usaremos en este programa.
* Todas estas variables están en `private`, por lo que se usarán sus *getters* y *setters* necesarios.

Tiene tres métodos principales:
1. **Calcular precio:** Es abstracto y será sobrescrito por sus otras clases.
2. **Reservar asientos:** Utiliza el array que creamos antes para poder guardar los asientos que queramos reservar. Comprueba que se pueda reservar y usa un **error personalizado** si se introduce un asiento que ya está ocupado o si no existe. Si se puede reservar, se cambia el asiento a `true`, haciendo que el programa vea que el asiento está ocupado.
3. **Mostrar asientos:** Nos sirve para mostrar la distribución de la sala usando "X" si está ocupado u "O" si no lo está.

### Subclases
* **Proyeccion Clasica:** No añade ninguna variable extra.
* **Proyeccion 3D:** Añade una variable `recargo`. Al sobrescribir el método de calcular precio, se sumará el precio base más el precio del recargo.

### Clase Main
Al final tenemos la clase Main, donde crearemos un menú interactivo. Dependiendo de la opción:
* Se podrá ver la información de la **Proyección 1** (siendo por la mañana y una proyección normal).
* Se podrá ver la información de la  **Proyección 2** (es por la tarde y es una proyección 3D utilizando recargo).

Después crearemos un método que gestionará las reservas utilizando el array que creamos en proyección. Dependiendo del asiento que queramos, nos dirá si está libre, ocupado o si no existe, usando la excepción personalizada que hemos creado.

## ¿Cómo ejecutarlo?
Dependiendo de si usas la terminal o un IDE (como IntelliJ o Visual Studio Code) para ejecutarlo:

### Terminal
Tendrás que poner java y el nombre del programa:
java Main

### Visual Studio Code/IntelliJ/Otros IDES compatibles con Java
Normalmente te servira con una flecha verde arriba a la derecha
