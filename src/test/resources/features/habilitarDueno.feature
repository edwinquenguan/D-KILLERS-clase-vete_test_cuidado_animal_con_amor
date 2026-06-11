# language: es
Característica: Habilitar propietario
  Como administrador de la clínica
  quiero habilitar un propietario previamente deshabilitado
  para que vuelva a aparecer como activo en el sistema

  Antecedentes:
    Dado que el usuario está autenticado en el sistema

  @habilitarDueno
  Escenario: Habilitar propietario deshabilitado exitosamente
    Dado que el usuario está en la página de propietarios
    Y existe un propietario deshabilitado previamente
      | nombre        | primerApellido |
      | ParaHabilitar | Prueba         |
    Cuando el usuario habilita al propietario previamente deshabilitado
    Entonces el propietario debería volver a estar activo en la lista
