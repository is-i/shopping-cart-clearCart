package isi.shoppingCart.usecases.services;

import isi.shoppingCart.entities.Cart;
import isi.shoppingCart.entities.Customer;
import isi.shoppingCart.entities.Product;
import isi.shoppingCart.infrastructure.repositories.InMemoryCartRepository;
import isi.shoppingCart.infrastructure.repositories.InMemoryCustomerRepository;
import isi.shoppingCart.infrastructure.repositories.InMemoryProductRepository;
import isi.shoppingCart.infrastructure.repositories.InMemoryPurchaseRepository;
import isi.shoppingCart.usecases.dto.OperationResult;
import isi.shoppingCart.usecases.ports.CartRepository;
import isi.shoppingCart.usecases.ports.CustomerRepository;
import isi.shoppingCart.usecases.ports.ProductRepository;
import isi.shoppingCart.usecases.ports.PurchaseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConfirmarCompraUseCaseTest {

    private CartRepository cartRepository;
    private CustomerRepository customerRepository;
    private PurchaseRepository purchaseRepository;
    private ProductRepository productRepository;
    private FakePaymentGateway paymentGateway;
    private ConfirmarCompraUseCase useCase;

    @BeforeEach
    void setUp() {
        cartRepository = new InMemoryCartRepository();
        customerRepository = new InMemoryCustomerRepository();
        purchaseRepository = new InMemoryPurchaseRepository();
        productRepository = new InMemoryProductRepository();
        paymentGateway = new FakePaymentGateway();
        useCase = new ConfirmarCompraUseCase(
                cartRepository, customerRepository,
                purchaseRepository, productRepository, paymentGateway
        );

        customerRepository.save(new Customer(1, "Cliente de prueba"));

        Product mouse = new Product(1, "Mouse", 80.0, 5);
        productRepository.save(mouse);

        Cart cart = new Cart();
        cart.addProduct(mouse);
        cartRepository.save(cart);
    }

    @Test
    void ClienteValidoYPagoAprobado() {
        OperationResult result = useCase.execute();

        assertEquals(true, result.isSuccess());
        assertEquals(true, result.getMessage().contains("confirmada"));
       }

    @Test
    void flujoCompleto_inventarioSeDescuenta() {
        useCase.execute();

        assertEquals(4, productRepository.findById(1).getAvailableQuantity());
    }

    @Test
    void flujoCompleto_compraQuedaRegistrada() {
        useCase.execute();

        assertEquals(1, purchaseRepository.findAll().size());
    }

    @Test
    void flujoCompleto_pagoRechazado() {
        Product laptop = new Product(2, "Laptop", 2500.0, 3);
        productRepository.save(laptop);

        Cart cart = new Cart();
        cart.addProduct(laptop);
        cartRepository.save(cart);

        OperationResult result = useCase.execute();

        assertEquals(false, result.isSuccess());
        assertEquals(true, result.getMessage().contains("Fondos insuficientes"));
        assertEquals(0, purchaseRepository.findAll().size());
    }
}
