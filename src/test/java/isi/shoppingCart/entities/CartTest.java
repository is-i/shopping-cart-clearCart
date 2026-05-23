package isi.shoppingCart.entities;

import static org.junit.jupiter.api.Assertions.*;
import isi.shoppingCart.usecases.dto.OperationResult;
import org.junit.jupiter.api.Test;

class CartTest {

    @Test
    void testAddProduct(){

        Cart cart = new Cart();

        Product product = new Product(1, "Product 1", 10.0,1);

        cart.addProduct(product);

        assertTrue(!cart.getItems().isEmpty(), "Carrito debería tener productos");

        cart.addProduct(product);

        assertEquals(2,cart.getQuantityByProductId(1), "La cantidad del producto debería ser 2");

    }

    @Test
    void getQuantityByProductId(){

        Cart cart = new Cart();

        Product product = new Product(1, "Product 1", 10.0,1);

        cart.addProduct(product);

        assertEquals(1,cart.getQuantityByProductId(product.getId()), "La cantidad del producto debería ser 1");
    }

    @Test
    void getTotal(){

        Cart cart = new Cart();

        Product product1 = new Product(1, "Product 1", 10.0,1);
        Product product2 = new Product(2, "Product 2", 20.0,1);

        cart.addProduct(product1);
        cart.addProduct(product2);

        assertEquals(30.0,cart.getTotal(), "El total del carrito debería ser 30.0");
    }

    @Test
    void testClearCart(){

        Cart cart = new Cart();

        cart.addProduct(new Product(1, "Product 1", 10.0,1));

        cart.clearCart();

        assertTrue(cart.getItems().isEmpty(),"Carrito debería estar vacio");
    }

    @Test
    void estaListoParaPago_retornaTrue_cuandoCarritoTieneProductosConStock() {
        Cart cart = new Cart();
        cart.addProduct(new Product(1, "Laptop", 2500.0, 3));
        cart.addProduct(new Product(2, "Mouse", 80.0, 2));

        assertTrue(cart.estaListoParaPago(), "Carrito con productos y stock suficiente debería estar listo para pago");
    }

    @Test
    void validarPago_retornaError_cuandoCarritoEstaVacio() {
        Cart cart = new Cart();

        OperationResult resultado = cart.validarPago();

        assertFalse(resultado.isSuccess(), "Carrito vacío no debería estar listo para pago");
        assertEquals("El carrito está vacío. Agrega productos antes de pagar.", resultado.getMessage());
    }

    @Test
    void validarPago_retornaError_cuandoStockInsuficiente() {
        Product mouse = new Product(2, "Mouse", 80.0, 1);
        Cart cart = new Cart();
        cart.addProduct(mouse);
        mouse.decreaseAvailableQuantity(1); // stock baja a 0 después de haber agregado

        OperationResult resultado = cart.validarPago();

        assertFalse(resultado.isSuccess(), "Carrito con stock insuficiente no debería estar listo para pago");
        assertTrue(resultado.getMessage().contains("Mouse"), "El mensaje debería mencionar el producto con problema");
    }
}