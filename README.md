# Gestor de Biblioteca

## Instrucciones de ejecución

1. Abrir el proyecto en NetBeans
2. Agregar todos los archivos `.java` al proyecto
3. Ejecutar la clase `Main.java`
4. Interactuar con el menú desde la consola

## Estructura del proyecto

```
GestorBiblioteca/
├── Prestable.java          → Interfaz con los métodos prestar() y devolver()
├── MaterialBiblioteca.java → Clase abstracta base para todos los materiales
├── Libro.java              → Clase concreta que hereda de MaterialBiblioteca
├── Biblioteca.java         → Clase que gestiona la lista de materiales
└── Main.java               → Clase principal con el menú interactivo
```

## Integrantes y rol de cada uno

| Integrante | Rol |
|------------|-----|
| (Nombre 1) | Clase Libro y MaterialBiblioteca |
| (Nombre 2) | Clase Biblioteca |
| (Nombre 3) | Main y menú interactivo |
| (Nombre 4) | Interfaz Prestable y pruebas |

## Desafíos encontrados

- Entender cómo usar una clase abstracta que al mismo tiempo implementa una interfaz
- Manejar correctamente el `sc.nextLine()` después de `sc.nextInt()` para evitar errores de entrada
- Implementar la búsqueda ignorando mayúsculas con `equalsIgnoreCase()`

## Uso de IA / herramientas externas

Se utilizó inteligencia artificial como apoyo para entender conceptos de herencia y polimorfismo. Todo el código fue revisado y comprendido por los integrantes del grupo.
