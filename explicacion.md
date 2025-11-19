# Ejercicios de Programación

Aquí te dejo una explicación de cada ejercicio, uno por uno. Lo hice de manera simple, como si estuviera anotando ideas mientras los resuelvo. Cada uno incluye qué pide y cómo se puede pensar para hacerlo.

## Ejercicio 1: Números primos en un rango
Pide dos números, inicio y fin, y mostrar los primos entre ellos. Usé una función para chequear si un número es primo, revisando divisores hasta la raíz cuadrada. Luego, un bucle recorre el rango y agrega los primos a una lista. Al final, imprime la lista.

## Ejercicio 2: Serie de Fibonacci con límite
Ingresa n y genera los primeros n números de Fibonacci. Empecé con 0 y 1, y en un bucle fui sumando el anterior con el actual, guardando cada uno en una lista. Fácil, solo variables acumuladoras.

## Ejercicio 3: Promedio de calificaciones
Pide calificaciones de varios estudiantes y calcula el promedio general, además de cuántos están arriba de ese promedio. Metí las califs en una lista, sumé y dividí para el promedio, luego conté con un filtro los que superan.

## Ejercicio 4: Tabla de multiplicar con formato
Ingresa un número y muestra su tabla del 1 al 10. Un bucle for simple que multiplica y imprime en líneas.

## Ejercicio 5: Adivina el número
Genera un número random del 1 al 50 y el usuario adivina. Mientras no acierte, dice si es más alto o bajo. Usé un while con condicionales.

## Ejercicio 6: Calculadora de edad exacta
Pide fecha de nacimiento y calcula edad en años, meses y días. Con fechas de Java, resto la fecha actual menos la de nacimiento y saco el período.

## Ejercicio 7: Cajero automático simplificado
Simula un cajero con saldo inicial. Menú para depositar, retirar, consultar o salir. Bucle while con opciones, validando retiros.

## Ejercicio 8: Buscar el valor máximo y mínimo
Pide n números y encuentra el mayor y menor. Los metí en una lista y usé max y min de la colección.

## Ejercicio 9: Contar palabras en una oración
Ingresa una oración y cuenta palabras, además de la longitud promedio. Dividí por espacios, conté y promedié longitudes.

## Ejercicio 10: Validar contraseña segura
Pide contraseña y valida si tiene 8+ chars, mayúscula, minúscula y número. Chequeé con métodos de string.

## Ejercicio 11: Clase Persona
Clase con nombre, edad, documento y método para saber si es mayor de edad. Simple encapsulamiento.

## Ejercicio 12: Clase Vehículo
Clase con marca, modelo, velocidad. Métodos acelerar y frenar que cambian la velocidad.

## Ejercicio 13: Cuenta Bancaria
Clase con titular, cuenta, saldo. Métodos depositar, retirar (sin negativo) y mostrar saldo.

## Ejercicio 14: Clase Estudiante
Clase con nombre, programa, califs. Método para promedio y si aprobó (sobre 3.0).

## Ejercicio 15: Herencia – Animales
Clase base Animal con hacerSonido. Perro y Gato heredan y sobrescriben el método.

## Ejercicio 16: Inventario de Productos
Clase Producto y Inventario que guarda productos. Métodos agregar, buscar y valor total.

## Ejercicio 17: Sistema Académico
Clases Docente, Estudiante, Curso. Curso tiene docente y estudiantes, método para listar estudiantes.

## Ejercicio 18: Polimorfismo – Figuras Geométricas
Clase abstracta Figura con calcularArea. Subclases Cuadrado, Círculo, Triángulo implementan su área.

## Ejercicio 19: Juego de Personajes
Clase Personaje con nombre, vida, poder. Método atacar que reduce vida del otro. Simulé batalla en un bucle.

## Ejercicio 20: Reloj Digital
Clase Reloj con hora, min, seg. Método incrementar segundo y mostrar hora formateada.

## Ejercicio 21: Números amigos
Dos números, chequear si suma de divisores propios del uno es el otro y viceversa. Función para suma divisores, comparé.

## Ejercicio 22: Caminos posibles en una cuadrícula
N x M, caminos de esquina a esquina bajando o derecha. Función recursiva sumando caminos de n-1,m y n,m-1.

## Ejercicio 23: Simulación de un sistema de colas
Clientes con tiempos aleatorios. Calculé tiempo total de espera y promedio. Usé cola y acumuladores.

## Ejercicio 24: Ahorcado básico
Palabra secreta random, usuario adivina letras. Bucle con intentos, muestra estado y checa si ganó o perdió.

## Ejercicio 25: Planificador de tareas
Clase Tarea con nombre, prioridad, estado. Planificador con lista, métodos agregar, completar, listar por estado.