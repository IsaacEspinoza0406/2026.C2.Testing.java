describe('Flujo de compras en SauceDemo', () => {
  it('Debe iniciar sesion y agregar 4 productos al carrito', () => {
    cy.log('Iniciando prueba en SauceDemo...');
    cy.visit('https://www.saucedemo.com');

    cy.log('Ingresando credenciales...');
    cy.get('#user-name').type('standard_user');
    cy.get('#password').type('secret_sauce');
    cy.get('#login-button').click();

    cy.log('Agregando 4 articulos al carrito...');
    const itemsToAdd = [
      '#add-to-cart-sauce-labs-backpack',
      '#add-to-cart-sauce-labs-bike-light',
      '#add-to-cart-sauce-labs-bolt-t-shirt',
      '#add-to-cart-sauce-labs-fleece-jacket'
    ];

    itemsToAdd.forEach(item => {
      cy.get(item).click();
    });

    cy.log('Verificando la cantidad en el carrito...');
    
    // Obtenemos el texto del carrito para hacer la validacion personalizada
    cy.get('.shopping_cart_badge').invoke('text').then((itemsInCart) => {
      if (itemsInCart === '4') {
        cy.log('RESULTADO: EXITO - Se agregaron correctamente 4 articulos al carrito.');
        console.log('RESULTADO: EXITO - Se agregaron correctamente 4 articulos al carrito.');
      } else {
        cy.log(`RESULTADO: FRACASO - Se esperaban 4 articulos, pero hay ${itemsInCart}`);
        console.error(`RESULTADO: FRACASO - Se esperaban 4 articulos, pero hay ${itemsInCart}`);
      }
      
      expect(itemsInCart).to.eq('4');
    });
  });
});
