# API Cursos - Evidencia
 
## Endpoints probados

- GET /api/cursos
<img width="1502" height="496" alt="image" src="https://github.com/user-attachments/assets/143d1786-3745-4022-b753-c40cdcf66bd6" />

- POST /api/cursos
<img width="886" height="337" alt="image" src="https://github.com/user-attachments/assets/410f6aff-cfd6-488a-8bbf-55cc9d79c8c7" />

## Resultados
- Curso válido: correcto
<img width="886" height="422" alt="image" src="https://github.com/user-attachments/assets/3ec1cea9-f48e-417c-a7ed-dd7c51935fae" />

- Validaciones funcionando
- Nombre Vacio /api/cursos
<img width="886" height="336" alt="image" src="https://github.com/user-attachments/assets/e39c4c66-29b9-41f6-82db-1f1d3e8771d8" />

- Horas Nulas /api/cursos
<img width="886" height="342" alt="image" src="https://github.com/user-attachments/assets/750d575c-d06f-42ba-80a5-5843ef4d4cda" />

## Aprendizaje
Uso de @RequestBody, @Valid, @NotNull y @NotBlank

@RequestBody: Convierte automaticamente en este caso los JSON a objetos del codigo
@Valid: Hace una validacion automatica de un objeto antes de llegar al controlador

La diferencia entre @NotNull y @NotBlank es que @NotNull solo valida que el valor no sea nulo,
y @NotBlank ademas de validar que no sea nulo agrega que no este vacio y que no hayan solamente espacion en blanco.

En este ejemplo en particular utilizamos List, ya que al ser un curso el numero de estudiantes puede variar,
por lo tanto un Arreglo no nos permitiria agregar o modificar el tamaño, en cambio un List su tamaño es dinamico.
