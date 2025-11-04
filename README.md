# 📄 Guía Rápida: Integración del Proyecto Concesionario Ronald

**URL del Repositorio:** `https://github.com/AndresPytho/Poryecto_concecionario_ronald.git`
**Rama Principal:** `main`
**IDE Recomendado:** NetBeans

---

## Prerrequisitos
1.  **Git** (y Git Bash).
2.  **JDK** (Java Development Kit).
3.  **NetBeans** (para abrir el proyecto Java).

---

## Fase 1: Clonar el Proyecto (Descarga Inicial)

Usa Git Bash para descargar el repositorio localmente.

1.  **Ubicación:** Sitúate en la carpeta donde guardas tus proyectos (ej: `cd ~/Documents/NetBeansProjects`).
2.  **Comando de Clonación:**
    ```bash
    git clone [https://github.com/AndresPytho/Poryecto_concecionario_ronald.git](https://github.com/AndresPytho/Poryecto_concecionario_ronald.git)
    ```
3.  **Autenticación:** Si se solicita, usa tu **Username** y tu **Token de Acceso Personal (PAT)** de GitHub.

---

## Fase 2: Configuración en NetBeans (Importación)

Una vez descargada la carpeta `Poryecto_concecionario_ronald`:

1.  Abre NetBeans.
2.  Ve a **File** $\rightarrow$ **Open Project...**.
3.  Selecciona la carpeta **`Poryecto_concecionario_ronald`** y haz clic en **Abrir**.
4.  **Verificación de BD:** Confirma que las credenciales en `src/Modelo_dao/Conexion.java` apunten a tu base de datos local o servidor configurado.

---

## Fase 3: Flujo de Trabajo Diario (Sincronización y Guardado)

Sigue siempre este ciclo para colaborar y mantener el código actualizado:

### 1. Al Iniciar: Obtener Cambios (Pull)
Descarga los últimos cambios de tus compañeros:
```bash
git pull origin main
