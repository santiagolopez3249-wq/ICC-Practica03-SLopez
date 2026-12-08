# ICC - Práctica 3

Esta es la práctica 3 de Introducción a Ciencias de la Computación: Contestadora.

**Alumno:** Santiago López Paulino

## Descripción
Aquí hice un simulador sencillo de una contestadora telefónica en la cual básicamente esta guarda mensajes en un arreglo de objetos, permite escucharlos y luego los marca como escuchados. La contestadora tiene capacidad para 10 mensajes por omisión, o bien la capacidad que se le indique al crearla.

## Estructura
SLopez/practica03/src/icc/
- Mensaje.java
- Contestadora.java

## Clases
**Mensaje**
- Guarda el contenido del mensaje y si ya fue escuchado.
- Cuenta con constructores, métodos de acceso y modificadores, además de `escuchar()` y `fueEscuchado()`.

**Contestadora**
- Funciona con un arreglo de objetos `Mensaje`.
- `agregarMensaje`: guarda el mensaje en la primera casilla vacía o con un mensaje ya escuchado, y si ya no hay espacio, muestra `La Contestadora está llena!`.
- `escucharMensaje`: muestra el mensaje más reciente que aún no se ha escuchado.
- `escucharMensajes`: muestra todos los mensajes pendientes y al final dice cuántos se escucharon.
- `main`: es el menú interactivo para probarlo.

## Compilar y ejecutar
Como los archivos usan `package icc;`, hay que compilar y ejecutar desde la carpeta `SLopez/practica03/src`:# ICC-Practica03-SLopez

javac icc/Mensaje.java icc/Contestadora.java
java icc.Contestadora
