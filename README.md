# **💰 Conversor de Coste de Viaje**

**Autor:** Alejandro Ramón Rolón Vázquez  
**Grupo:** Viajeros Creativos  

---

## 📖 Descripción

Esta aplicación Android permite **calcular el coste aproximado de un viaje** según diferentes parámetros como distancia, tipo de transporte y consumo estimado.  

Está diseñada usando **Data Binding** para enlazar la interfaz XML con la lógica en Java de manera eficiente y es compatible con **multilenguaje** (español e inglés), aplicando conceptos de internacionalización (i18n).

El objetivo es crear una herramienta **útil, funcional y fácil de usar**, aplicando buenas prácticas de desarrollo Android.

---

## ⚙️ Funcionalidades

- Cálculo de coste según:  
  - Distancia (km)  
  - Tipo de transporte (coche, moto, transporte público)  
  - Precio del combustible o tarifa del transporte  
- Interfaz clara con **Data Binding**  
- Multilenguaje: español e inglés  
- Resultados instantáneos al modificar los valores  

---

## 🛠 Requisitos

- **Android Studio Narwhal 3 Feature Drop | 2025.1.3**  
- JDK 17 o superior  
- Dispositivo o emulador Android con API 24 o superior  

---

## 🚀 Instalación y Ejecución

1. Descargar o clonar el proyecto en tu computadora.  
2. Abrir **Android Studio 2025.1.3**.  
3. Seleccionar **Open an existing project** y navegar hasta la carpeta del proyecto.  
4. Esperar a que Android Studio sincronice y compile el proyecto.  
5. Conectar un dispositivo Android o iniciar un emulador.  
6. Hacer clic en **Run > Run 'app'** para instalar y ejecutar la aplicación.

> **Nota:** La primera compilación puede tardar unos minutos mientras se generan los archivos de Data Binding.

---

## 📝 Uso de la App

1. Ingresar la **distancia del viaje** en kilómetros.  
2. Seleccionar el **tipo de transporte**.  
3. Ingresar el **precio del combustible** (si aplica) o tarifa del transporte.  
4. El **coste estimado del viaje** se mostrará automáticamente en pantalla.  
5. Cambiar el idioma del dispositivo para ver la interfaz en inglés o español.

---

## 📂 Estructura del Proyecto

- `app/src/main/java/...` → Código en **Java**  
- `app/src/main/res/layout/...` → Interfaces **XML**  
- `app/src/main/res/values/strings.xml` → Textos en español   
- `app/src/main/res/values/colors.xml` → Colores de la app  
- `app/src/main/res/values/styles.xml` → Estilos de diseño  

---

## 🎯 Conclusión

Esta aplicación combina **Data Binding**, **internacionalización** y **lógica en Java** para crear una herramienta práctica y educativa. Permite entender cómo enlazar datos en tiempo real con la interfaz, aplicar traducciones y desarrollar una app funcional desde cero.
