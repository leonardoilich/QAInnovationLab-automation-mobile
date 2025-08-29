@CarritoTest
Feature: Validar carrito de compras en aplicación SauceLabs
  Como usuario de la tienda en línea
  Quiero agregar productos al carrito
  Para validar que se actualice correctamente

  Background:
    Given estoy en la aplicación de SauceLabs
    And valido que carguen correctamente los productos en la galeria

  Scenario Outline: Agregar productos al carrito
    When agrego <UNIDADES> del siguiente producto "<PRODUCTO>"
    Then valido el carrito de compra actualice correctamente

    Examples:
      | PRODUCTO                  | UNIDADES |
      | Sauce Labs Backpack       | 1        |
      | Sauce Labs Bolt - T-Shirt | 1        |
      | Sauce Labs Bike Light     | 2        |