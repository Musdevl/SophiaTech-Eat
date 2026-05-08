package fr.unice.polytech.unit_test.services;

import exception.customer.CustomerAlreadyExists;
import exception.customer.CustomerDoesNotExist;
import fr.unice.polytech.entities.customer.Customer;
import fr.unice.polytech.entities.order.Order;
import fr.unice.polytech.services.CustomerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    private CustomerService customerService;
    private Customer customer;

    @BeforeEach
    void setUp() {
        customerService = new CustomerService();
        customerService.clearRepository();
        customer = customerService.createCustomer("Dorian");
    }

    @Test
    void addCustomer() {
        Customer newCustomer = new Customer("Dorianne");
        customerService.addCustomer(newCustomer);
        assertEquals(newCustomer, customerService.getCustomer("Dorianne"));
    }

    @Test
    void createCustomer() {
        Customer c = customerService.createCustomer("TestCustomer");
        assertNotNull(c);
        assertEquals("TestCustomer", c.getCustomerName());
        customerService.addCustomer(c);
        assertThrows(CustomerAlreadyExists.class, () -> customerService.createCustomer("TestCustomer"));
    }

    @Test
    void getCustomer() {
        Customer c = customerService.getCustomer("Dorian");
        assertEquals(customer, c);
        assertThrows(CustomerDoesNotExist.class, () -> customerService.getCustomer("Inexistant"));
    }

    @Test
    void addOrderToHistory() {
        Order o = Mockito.mock(Order.class);
        customerService.addOrderToHistory(o.getId(), "Dorian");
        List<Integer> history = customerService.getCustomerHistory("Dorian");
        assertTrue(history.contains(o.getId()));
        assertThrows(CustomerDoesNotExist.class, () -> customerService.getCustomerHistory("Inexistant"));
    }

    @Test
    void checkUserAccount() {
        // client inexistant -> création
        customerService.createCustomerIfNotExist("NewCustomer");
        Customer c = customerService.getCustomer("NewCustomer");
        assertNotNull(c);
    }

}
