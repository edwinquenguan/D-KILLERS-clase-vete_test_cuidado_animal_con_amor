# language: es
Característica: Visualizar citas
  Como personal de la clínica
  quiero acceder al módulo de citas
  para revisar las citas agendadas

  Antecedentes:
    Dado que el usuario está autenticado en el sistema

  @verCitas
  Escenario: La tabla de citas carga correctamente
    Dado que el usuario está en la página de citas
    Entonces la página de citas debería mostrar la tabla de citas agendadas
