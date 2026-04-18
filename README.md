# Proyecto: Semana08_Excepciones_Hilos

## Descripción
Este proyecto simula una cuenta bancaria donde varios cajeros (hilos) intentan retirar dinero al mismo tiempo.

## Tecnologías
- Java
- Maven

## Manejo de Excepciones
Se implementó una excepción personalizada llamada `SaldoInsuficienteException`, la cual se lanza cuando un cajero intenta retirar más dinero del saldo disponible.

Esto permite controlar errores y mostrar mensajes claros sin que el programa falle.

## Sincronización

### Con synchronized:
- Los hilos se ejecutan uno por uno
- Se evita que el saldo sea incorrecto
- No hay errores de concurrencia

### Sin synchronized:
- Varios hilos acceden al saldo al mismo tiempo
- Puede haber saldo negativo
- Se generan errores llamados "condiciones de carrera"

## Resultado
El uso de synchronized garantiza que el saldo de la cuenta sea correcto incluso cuando varios hilos intentan acceder al mismo tiempo.