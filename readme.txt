===========================================================
INSTRUCCIONES DE EJECUCIÓN - PRUEBA AUTOMATIZADA COMPRAS DE PRODUCTOS EN DEMOBLAZE
============================================================

------------------------------------------------------------------------
1. REQUISITOS PREVIOS
------------------------------------------------------------------------
- Java JDK 11 o superior instalado y configurado.
- Apache Maven configurado en las variables de entorno.
- Google Chrome instalado.

------------------------------------------------------------------------
2. PASOS PARA LA EJECUCIÓN:
------------------------------------------------------------------------
1. Clonar el repositorio localmente desde GitHub.
2. Abrir una terminal en la raíz del proyecto.
3. Ejecutar el comando para limpiar el proyecto y correr los escenarios de prueba:
   mvn clean test
4. Para generar el reporte visual interactivo de Serenity, ejecutar:
   mvn serenity:aggregate
------------------------------------------------------------------------
3. VISUALIZACIÓN DEL REPORTE
------------------------------------------------------------------------
Una vez completada la ejecución, el reporte interactivo con las evidencias
y capturas de pantalla se encuentra en la siguiente ruta:

target/site/serenity/index.html
(Se puede abrir directamente haciendo doble clic sobre el archivo index.html
para desplegarlo en el navegador Google Chrome o en caso
de MAC se debe dar clic derecho en el archivo index.html - Open in - Finder
y una vez abierto en finder damos doble clic en index.html).