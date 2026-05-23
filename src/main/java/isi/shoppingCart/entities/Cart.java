package isi.shoppingCart.entities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import isi.shoppingCart.usecases.dto.OperationResult;

public class Cart {
    private List<CartItem> items;

    public Cart() {
        items = new ArrayList<CartItem>();
    }

    public List<CartItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void addProduct(Product product) {
        int i;

        for (i = 0; i < items.size(); i++) {
            CartItem item = items.get(i);

            if (item.getProduct().getId() == product.getId()) {
                item.increaseQuantity();
                return;
            }
        }

        items.add(new CartItem(product, 1));
    }

    public void removeProduct(int productID, int quantityToRemove) {
        int i;
        for (i = 0; i < items.size(); i++) {

            CartItem item = items.get(i);

            if(item.getProduct().getId() == productID ){

                if(item.getQuantity() == 1){

                    items.remove(i);
                    return;
                }else if (item.getQuantity() > quantityToRemove){

                    items.get(i).decreaseQuantity();
                    return;
                } else {

                    items.remove(i);
                }
            }
        }
    }

    public int getQuantityByProductId(int productId) {
        int i;

        for (i = 0; i < items.size(); i++) {
            CartItem item = items.get(i);

            if (item.getProduct().getId() == productId) {
                return item.getQuantity();
            }
        }

        return 0;
    }

    public double getTotal() {
        double total = 0.0;
        int i;

        for (i = 0; i < items.size(); i++) {
            total = total + items.get(i).getSubtotal();
        }

        return total;
    }

    public void clearCart() {
        items.clear();
    }

    public boolean estaListoParaPago(){
        return validarPago().isSuccess();
    }

    public OperationResult validarPago() {
        if (items.isEmpty()) {
            return OperationResult.fail("El carrito está vacío. Agrega productos antes de pagar.");
        }

        for (int i = 0; i < items.size(); i++) {
            CartItem item = items.get(i);
            if (item.getQuantity() > item.getProduct().getAvailableQuantity()) {
                return OperationResult.fail(
                        "Stock insuficiente para: " + item.getProduct().getName() +
                                ". Disponible: " + item.getProduct().getAvailableQuantity() +
                                ", en carrito: " + item.getQuantity()
                );
            }
        }

        return OperationResult.ok("Carrito listo para pagar.");
    }
}

