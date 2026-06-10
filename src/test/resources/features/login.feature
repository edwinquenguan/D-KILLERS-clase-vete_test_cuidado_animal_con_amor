# language: es
Característica: Inicio de sesión
  Como personal de la clínica veterinaria
  quiero iniciar sesión en el sistema
  para acceder al panel de administración

  @autenticacion
  Escenario: Verificar autenticación exitosa
    Dado que el usuario está en la página de inicio de sesión
    Cuando el usuario ingresa credenciales válidas
      | email                   | password |
      | admin@cuidadoanimal.com | admin123 |
    Entonces el usuario debería estar en la página de mascotas
