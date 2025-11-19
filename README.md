# 🧠 Actividad 2 – Programación Multitarea en Java
## 📌 Descripción de la actividad

En esta actividad he creado un programa en Java que muestra la tabla de multiplicar del número 5 usando el hilo principal del proceso.
El objetivo es practicar el manejo básico de hilos: obtener información del hilo, pausarlo, cambiar su nombre y modificar su prioridad.

## 🧵 Hilo principal

Al iniciar el programa, capturo el hilo principal con:
```java
Thread hiloPrincipal = Thread.currentThread();
```

Antes de realizar cualquier operación, se muestra la información completa del hilo utilizando toString(). Esto permite ver su nombre, prioridad y estado inicial.

## 🔁 Generación de la tabla del 5

Se utiliza un bucle for para generar la tabla:

- Del 1 al 10

- Mostrando cada operación

Pausando el hilo 500 ms en cada repetición:
````java
Thread.sleep(500);
````

Esto simula una ejecución más lenta y permite observar cómo el hilo va cambiando de estado durante el programa.

 ## 🛠 Cambios realizados al final del programa

Al final del código, modifico:

- El nombre del hilo

- La prioridad (se establece la máxima)
```java
hiloPrincipal.setName("Hilo-Principal-Tabla5");
hiloPrincipal.setPriority(Thread.MAX_PRIORITY);
```

Después de hacer estos cambios, vuelvo a mostrar la información del hilo para ver cómo ha quedado finalmente.

## ❓ Preguntas de la actividad
### ✔ ¿Para qué sirve cambiar la prioridad de un hilo?

- La prioridad sirve para indicarle al sistema qué hilos deberían tener preferencia al usar la CPU.
Un hilo con mayor prioridad puede ejecutarse más veces o antes que otros cuando hay competencia por los recursos.
No es una garantía absoluta, pero sí una pista para el planificador.

### ✔ ¿Por qué estados ha pasado el hilo principal? ¿En qué orden?

El hilo principal pasa por estos estados:

- RUNNABLE – cuando el programa arranca y el hilo empieza a ejecutar el main.

- TIMED_WAITING – cada vez que entra en Thread.sleep(500).

- RUNNABLE – cuando termina cada pausa y sigue ejecutando el bucle.

- TERMINATED – al finalizar el método main.

En total:
- Pasa 10 veces por TIMED_WAITING y vuelve 10 veces a RUNNABLE.

## 📂 Código del programa

```java
public class Tabla5 {
public static void main(String[] args) {

        Thread hiloPrincipal = Thread.currentThread();

        System.out.println("Antes de empezar: " + hiloPrincipal);

        for (int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("El hilo fue interrumpido.");
            }
        }

        hiloPrincipal.setName("Hilo-Principal-Tabla5");
        hiloPrincipal.setPriority(Thread.MAX_PRIORITY);

        System.out.println("Al final del programa: " + hiloPrincipal);
    }
}
```
## 👤 Autor

- Santiago Lafuente Hernández
- 2º DAM – Programación Multiproceso
- README desarrollado con ayuda de ChatGPT-5