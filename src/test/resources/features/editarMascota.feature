# language: es
Característica: Editar mascota
  Como veterinario de la clínica
  quiero editar la información de una mascota
  para actualizar sus datos en el sistema

  Antecedentes:
    Dado que el usuario está autenticado en el sistema

  @editarMascota
  Escenario: Editar nombre de la primera mascota de la lista
    Dado que el usuario está en la página de mascotas
    Cuando edita la primera mascota de la lista con nuevos datos
      | nombre          |
      | Toby Modificado |
    Entonces la mascota editada debería aparecer en la lista
