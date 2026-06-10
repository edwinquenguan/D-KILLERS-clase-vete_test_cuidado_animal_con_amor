# language: es
Característica: Crear propietario
  Como recepcionista de la clínica
  quiero registrar un nuevo propietario
  para gestionar sus mascotas en el sistema

  Antecedentes:
    Dado que el usuario está autenticado en el sistema

  @crearDueno
  Escenario: Registrar propietario exitosamente
    Dado que el usuario está en la página de propietarios
    Cuando registra un nuevo propietario con datos válidos
      | nombre | primerApellido |
      | Nuevo  | Propietario    |
    Entonces el propietario debería aparecer en la lista
