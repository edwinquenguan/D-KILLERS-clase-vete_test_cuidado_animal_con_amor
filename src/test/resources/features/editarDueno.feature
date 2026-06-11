# language: es
Característica: Editar propietario
  Como recepcionista de la clínica
  quiero editar la información de un propietario
  para mantener los datos actualizados en el sistema

  Antecedentes:
    Dado que el usuario está autenticado en el sistema

  @editarDueno
  Escenario: Editar datos del primer propietario de la lista
    Dado que el usuario está en la página de propietarios
    Cuando edita el primer propietario de la lista con nuevos datos
      | nombre    | primerApellido |
      | Rigoberto | Vargas         |
    Entonces el propietario editado debería aparecer en la lista
