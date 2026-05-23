package isi.shoppingCart.usecases.services;

import isi.shoppingCart.entities.Cart;
import isi.shoppingCart.entities.CartItem;
import isi.shoppingCart.entities.Product;
import isi.shoppingCart.usecases.dto.OperationResult;
import isi.shoppingCart.usecases.ports.CartRepository;
import isi.shoppingCart.usecases.ports.ProductRepository;


public class RemoveItemCartUseCase {

    private CartRepository cartRepository;
    private ProductRepository productRepository;
    public RemoveItemCartUseCase(CartRepository cartRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    public OperationResult execute(int productID,int quantityToRemove) {

        Cart cart = cartRepository.getCart();
        if (cart == null) {
            return OperationResult.fail("Cart vacio");
        }

        boolean existe = false;
        for (int i= 0; i < cart.getItems().size(); i++) {
            if(cart.getItems().get(i).getProduct().getId() == productID){
                existe = true;
            }
        }
        if (!existe) {
            return OperationResult.fail("El producto no existe");
        }

        cart.removeProduct(productID,quantityToRemove);
        cartRepository.save(cart);

        return OperationResult.ok("Eliminado correctamente");
    }
}
