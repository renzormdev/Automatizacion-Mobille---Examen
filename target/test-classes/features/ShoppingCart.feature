@ShoppingCart
Feature: Validar funcionalidad del carrito de compras.

  @test1
  Scenario Outline: Funcionalidad
    Given estoy en la aplicación de SauceLabs
    And valido que carguen correctamente los productos en la galeria
    When agrego <nbUnits> unidad(es) del siguiente producto <nameProduct>
    Then valido el carrito de compra actualice correctamente
    Examples:
      | nbUnits | nameProduct                 |
      | 1       | "Sauce Labs Backpack"       |
      | 1       | "Sauce Labs Bolt T-Shirt"   |
      | 2       | "Sauce Labs Bike Light"     |