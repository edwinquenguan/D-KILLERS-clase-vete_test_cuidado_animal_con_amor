# language: es
Característica: Crear mascota
  Como veterinario de la clínica
  quiero registrar una nueva mascota
  para llevar el control de los pacientes

  Antecedentes:
    Dado que el usuario está autenticado en el sistema
    Y que el usuario está en la página de propietarios
    Y existe un propietario registrado para la mascota
      | nombre | primerApellido |
      | Juan   | Alvarez        |

  @crearMascota
  Escenario: Registrar mascota exitosamente
    Dado que el usuario está en la página de mascotas
    Cuando registra una nueva mascota con datos válidos
      | nombre     | propietario | especie | raza               |
      | TestPeque  | Juan Alvarez  | Perro   | Labrador Retriever |
    Entonces la mascota debería aparecer en la lista
