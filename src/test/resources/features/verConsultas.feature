# language: es
Característica: Visualizar consultas médicas
  Como personal de la clínica
  quiero acceder al módulo de consultas
  para revisar el historial médico de las mascotas

  Antecedentes:
    Dado que el usuario está autenticado en el sistema

  @verConsultas
  Escenario: El módulo de consultas carga correctamente
    Dado que el usuario está en la página de consultas
    Entonces la página de consultas debería mostrar el título correctamente
