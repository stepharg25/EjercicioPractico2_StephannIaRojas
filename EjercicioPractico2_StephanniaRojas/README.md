# Ejercicio Practico 2 - Plataforma Académica

Instrucciones rápidas para ejecutar y probar la aplicación localmente.

## Requisitos
- Java 17
- Maven
- Base de datos MySQL (o H2 si configuras otra fuente)

## Ejecutar desde NetBeans
1. Importa el proyecto como proyecto Maven.
2. Ejecuta desde NetBeans (Run → Run Project). NetBeans compilará y levantará la aplicación.

## Ejecutar desde PowerShell
```powershell
cd 'C:\Users\XT\Documents\NetBeansProjects\EjercicioPractico2_StephanniaRojas'
mvn -DskipTests spring-boot:run
```

## Endpoints principales
- `/login` → formulario de login (ya existe en `src/main/resources/templates/auth/login.html`).
- `/dashboard` → página principal.
- `/admin/usuarios` → Gestión de usuarios (Listar/Crear/Editar/Eliminar/Detalle).
- `/admin/roles` → Gestión de roles (CRUD de roles).
- `/perfil` → Perfil del usuario autenticado.
- `/profesor/reportes` → Página de reportes para profesores.
- `/consultas` → Página con resultados de consultas JPA avanzadas.

## Datos de prueba
Hay dos formas de tener datos:

1. SQL manual (si ya tienes la BD):

```sql
INSERT INTO rol (nombre, descripcion) VALUES
('ADMIN', 'Administrador del sistema'),
('PROFESOR', 'Usuario con permisos de consulta'),
('ESTUDIANTE', 'Acceso limitado a información personal');

INSERT INTO usuario (nombre, apellido, email, password, rol_id) VALUES
('Carlos', 'Ramírez', 'c.ramirez@correo.com', '12345', 1),
('Ana', 'Soto', 'ana.soto@correo.com', '12345', 3),
('Luisa', 'Fernández', 'l.fernandez@correo.com', '12345', 2);
```

2. Auto-inicializador en el proyecto: si no hay roles ni usuarios, el `CommandLineRunner` (`ProjectConfig.DataInitializer`) creará automáticamente los roles `ADMIN`, `PROFESOR`, `ESTUDIANTE` y un usuario admin con:

- Email: `admin@correo.com`
- Contraseña: `12345`

## Nota importante de seguridad (desarrollo)
Para facilitar pruebas, la aplicación está configurada en modo desarrollo para aceptar contraseñas en texto plano (el `PasswordEncoder` compara `raw.equals(stored)`).

Esto significa que si tus usuarios en la BD tienen contraseña `12345` sin hash, podrás iniciar sesión con esa contraseña.

Advertencia: esto es inseguro. Antes de pasar a un entorno real, realiza:

1. Restaurar el `PasswordEncoder` a `BCryptPasswordEncoder` en `ProjectConfig.SecurityConfig`.
2. Generar hashes bcrypt para las contraseñas existentes y actualizar la columna `password` en la tabla `usuario`.
   - Puedes usar el endpoint `/api/generate-hash?password=12345` si arrancas la app temporalmente con el encoder BCrypt activado.
3. Habilitar CSRF y revisar las reglas de autorización.

Si quieres que haga esta migración por ti (activar BCrypt y generar scripts SQL para actualizar los hashes), dime y lo preparo.

## Qué falta o mejorar (opcional)
- Añadir validaciones en formularios del lado servidor.
- Evitar eliminación de roles que todavía estén asignados a usuarios.
- Añadir pruebas unitarias e integración.

---
Si prefieres, puedo ahora:

- A: Restaurar seguridad con BCrypt y ayudarte a migrar las contraseñas.
- B: Mantener la configuración actual y crear tests mínimos.
- C: Mejorar validaciones y proteger eliminación de roles.

Indica la opción y procedo.
