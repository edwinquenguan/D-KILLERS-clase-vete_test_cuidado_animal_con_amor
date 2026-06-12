# language: es
Característica: Deshabilitar mascota
  Como administrador de la clínica
  quiero deshabilitar una mascota
  para que no aparezca activa en el sistema

  Antecedentes:
    Dado que el usuario está autenticado en el sistema
    Y que el usuario está en la página de propietarios
    Y existe un propietario registrado para la mascota
      | nombre | primerApellido |
      | Juan   | Alvarez        |

  @deshabilitarMascota
  Escenario: Deshabilitar mascota registrada
    Dado que el usuario está en la página de mascotas
    Y existe una mascota para deshabilitar
      | nombre      | propietario | especie | raza               |
      | MascDeshab  | Juan Alvarez  | Perro   | Labrador Retriever |
    Cuando el usuario deshabilita la mascota recién creada
    Entonces la mascota debería aparecer como inactiva en la lista
