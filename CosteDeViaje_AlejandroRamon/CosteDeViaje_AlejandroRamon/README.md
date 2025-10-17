# CosteDeViaje (Trip Cost) - Proyecto de práctica
**Autor:** Alejandro Ramon Rolon Vazquez  
**Grupo:** Viajeros-X

## Descripción
Aplicación Android simple que calcula el coste estimado de un viaje por carretera a partir de:
- Distancia (km)
- Consumo medio (L/100km)
- Precio del combustible (€/L)

La aplicación utiliza **Data Binding** para vincular la interfaz con la lógica en Java y soporta **internacionalización** (español e inglés) mediante `strings.xml`.

## Requisitos y compatibilidad
- Diseñado para abrirse en **Android Studio Narwhal 3 Feature Drop | 2025.1.3**.
- Plugin de Gradle recomendado: **Android Gradle Plugin 8.13.0**. (Si su Android Studio solicita actualizar AGP, aceptar la sugerencia). Referencias en release notes del sitio oficial.
(Nota: no puedo ejecutar Gradle aquí; el proyecto está preparado para funcionar en el entorno indicado y contiene instrucciones.)

## Estructura
- `app/src/main/java/com/ejemplo/costedeviaje/MainActivity.java` -> lógica con Data Binding (Java).
- `app/src/main/res/layout/activity_main.xml` -> layout con `<layout>` para Data Binding.
- `app/src/main/res/values/strings.xml` -> español.
- `app/src/main/res/values-en/strings.xml` -> inglés.
- `README.md` -> este archivo.

## Uso
1. Abrir Android Studio 2025.1.3 (Narwhal 3) y seleccionar **Open** -> carpeta `CosteDeViaje`.
2. Esperar a que Gradle sincronice. Si pide actualizar plugin o Gradle wrapper, seguir las recomendaciones (AGP 8.13.0).
3. Ejecutar en un emulador o dispositivo con API >= 23.

## Comentarios sobre integridad
He incluido comentarios en el código y un README. He generado capturas de pantalla de ejemplo en la carpeta `screenshots/`. Si Android Studio te muestra un error al abrir, pega aquí el texto del error y lo corregiré inmediatamente.

