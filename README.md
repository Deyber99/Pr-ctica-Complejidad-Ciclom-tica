# Práctica Complejidad Ciclomática

Se desea desarrollar un programa que gestione la calificación final de un alumno a partir de tres notas
y el porcentaje de asistencia. El programa deberá pedir los datos, validarlos, decidir el resultado final e
informar al usuario.
Datos de entrada
 Nota del examen (entre 0 y 10).
 Nota de prácticas (entre 0 y 10).
 Nota de proyecto (entre 0 y 10).
 Porcentaje de asistencia (entre 0 y 100).
Reglas de funcionamiento
1. Si alguna nota está fuera del rango 0-10, el programa mostrará el mensaje "Error: nota no
   válida" y finalizará.
2. Si la asistencia está fuera del rango 0-100, el programa mostrará el mensaje "Error: asistencia
   no válida" y finalizará.
3. Si la asistencia es menor que 75, el alumno quedará "No apto por faltas", independientemente
   de las notas.
4. Si la asistencia es válida y suficiente, se calculará la nota final con la fórmula: notaFinal =
   examen * 0.5 + practicas * 0.3 + proyecto * 0.2.
5. Si la nota final es menor que 5, el resultado será "Suspenso".
6. Si la nota final es mayor o igual que 5 y menor que 9, el resultado será "Aprobado".
7. Si la nota final es mayor o igual que 9, el resultado será "Sobresaliente".