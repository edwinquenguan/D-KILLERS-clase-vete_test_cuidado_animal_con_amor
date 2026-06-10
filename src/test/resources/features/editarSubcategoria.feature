# language: es
# author: EdwinQuenguan

Característica: Editar Subcategoria


  Antecedentes:
    Dado que el usuario está en la página de inicio de sesión
    Cuando el usuario ingresa credenciales válidas
      | usuario           | clave |
      | prueba1@gmail.com | 12345.*|

  @editarSubcategoria
  Esquema del escenario: Editar subcategoria correctamente
    Cuando se modifican los datos de la subcategoria
      | categoria   | nombre   |
      | <categoria> | <nombre> |

    Entonces el sistema confirma que la subcategoria fue editada correctamente

    Ejemplos:
      | categoria | nombre |
      | nova      | pruebi |