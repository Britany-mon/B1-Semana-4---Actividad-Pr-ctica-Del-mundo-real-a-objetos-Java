# B1-Semana-4---Actividad-Pr-ctica-Del-mundo-real-a-objetos-Java

Proyecto EntornoPOO — Clases modelo para la actividad de POO.

Cómo compilar y ejecutar (Windows PowerShell)

1. Requisitos
	- Java 11 o superior
	- Maven instalado y en PATH

2. Ejecutar tests

```powershell
mvn test
```

3. Compilar y ejecutar la clase Main

```powershell
mvn -DskipTests=true package
java -cp target/EntornoPOO-1.0-SNAPSHOT.jar modelo.Main
```

Estructura principal
- `src/main/java/modelo` — clases: `CafeEspecialidad`, `TicketTransporte`, `PerfilRedSocial`, `Main`.
- `src/test/java/modelo` — pruebas JUnit para `CafeEspecialidad`, `TicketTransporte` y `PerfilRedSocial`.

Notas
- Si `mvn` no está disponible, importa el proyecto en un IDE compatible con Maven (IntelliJ/Eclipse/VS Code) y ejecuta desde allí.
