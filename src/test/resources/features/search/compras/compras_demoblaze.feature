# language: es
@PruebaDemoblaze
Requisito: Flujo de compra completo en Demoblaze

  Escenario: Agregar dos productos al carrito y finalizar la compra exitosamente
    Dado que el usuario ingresa a la página de Demoblaze
    Cuando agrega los siguientes productos al carrito:
      | producto          |
      | Samsung galaxy s6 |
      | Nokia lumia 1520  |
    Y visualiza el carrito de compras
    Y completa el formulario de compra con los datos requeridos:
      | nombre  | pais    | ciudad | tarjeta    | mes | ano  |
      | Abigail | Ecuador | Quito  | 1234567890 | 12  | 2026 |
    Entonces la compra debe finalizarse con éxito mostrando un mensaje de confirmación