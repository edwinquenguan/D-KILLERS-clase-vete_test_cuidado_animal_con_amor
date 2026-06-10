# language: es
Característica: Deshabilitar propietario
  Como administrador de la clínica
  quiero deshabilitar un propietario
  para que no aparezca en la lista de propietarios activos

  Antecedentes:
    Dado que el usuario está autenticado en el sistema

  @deshabilitarDueno
  Escenario: Deshabilitar propietario registrado
    Dado que el usuario está en la página de propietarios
    Y existe un propietario para deshabilitar
      | nombre | primerApellido |
      | Para   | Deshabilitar   |
    Cuando el usuario deshabilita al propietario recién creado
    Entonces el propietario no debería estar en la lista activa
