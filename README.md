# Botiquín – CRUD de escritorio (Java Swing + PostgreSQL)

Aplicación de escritorio para gestionar los medicamentos de un botiquín.
Esta es la **base** del proyecto: la lista (`listar`) funciona; agregar, modificar
y eliminar están marcados con `// TODO` para completarlos.

## Requisitos

- JDK 21
- Maven 3.9+ (o el Maven integrado de IntelliJ)
- Docker Desktop (con Docker Compose)

No se necesita internet para usar la app una vez descargada la imagen `postgres:16`
y las dependencias de Maven.

## Estructura

```
botiquin/
├── docker-compose.yml        # PostgreSQL 16 (contenedor botiquin-db)
├── init.sql                  # Crea la tabla medicamento + 3 datos de ejemplo
├── .env.example              # Variables de conexión (copiar a .env)
├── docs/mockup.md            # Boceto de la pantalla principal
└── src/main/java/org/example/
    ├── Main.java             # Punto de entrada
    ├── modelo/Medicamento.java
    ├── db/Conexion.java      # Conexión JDBC (lee variables de entorno)
    ├── dao/MedicamentoDAO.java   # listar() listo; agregar/modificar/eliminar TODO
    └── vista/VentanaPrincipal.java # Formulario + JTable + botones (TODO)
```

## 1. Levantar la base de datos

```bash
# (opcional) copiar la configuración y editarla si hace falta
cp .env.example .env          # en PowerShell: Copy-Item .env.example .env

# levantar PostgreSQL en segundo plano
docker compose up -d

# comprobar que está corriendo
docker ps                     # debe aparecer botiquin-db en el puerto 5432
```

`init.sql` se ejecuta **solo la primera vez** (cuando el volumen está vacío).
Para reiniciar la base desde cero (borra todos los datos):

```bash
docker compose down -v
docker compose up -d
```

Consultar la base desde la terminal:

```bash
docker exec -it botiquin-db psql -U botiquin -d botiquin -c "SELECT * FROM medicamento;"
```

## 2. Ejecutar la aplicación

**Desde IntelliJ:** abrir el proyecto, esperar a que Maven descargue las dependencias
y ejecutar `org.example.Main`.

**Desde la terminal:**

```bash
mvn compile exec:java -Dexec.mainClass=org.example.Main
```

La app se conecta por defecto a `localhost:5432`, base `botiquin`, usuario
`botiquin`, contraseña `botiquin`. Para usar otros valores, defina las variables de
entorno `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER` y `DB_PASSWORD` (en IntelliJ:
*Run → Edit Configurations → Environment variables*). Ojo: la app Java **no** lee
el archivo `.env` por sí sola; ese archivo lo usa Docker Compose.

## 3. Tareas pendientes (TODO)

Buscar `TODO` en el código (IntelliJ: ventana *TODO*, `Alt+6`):

| Archivo | Método | Qué hacer |
|---|---|---|
| `dao/MedicamentoDAO.java` | `agregar()` | `INSERT` con `PreparedStatement` |
| `dao/MedicamentoDAO.java` | `modificar()` | `UPDATE ... WHERE id = ?` |
| `dao/MedicamentoDAO.java` | `eliminar()` | `DELETE ... WHERE id = ?` |
| `vista/VentanaPrincipal.java` | `agregar()` | Validar formulario, llamar al DAO, recargar tabla |
| `vista/VentanaPrincipal.java` | `modificar()` | Usar la fila seleccionada, validar, llamar al DAO |
| `vista/VentanaPrincipal.java` | `eliminar()` | Confirmar, llamar al DAO, recargar tabla |

Ya existen utilidades en la ventana: `cargarTabla()`, `idSeleccionado()`,
`limpiarFormulario()` y `mostrarError()`.
