package dev.bank.openbank.controller;

import dev.bank.openbank.database.model.CustomerEntity;
import dev.bank.openbank.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor

public class CustomerController {

    private final CustomerService customerService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<CustomerEntity> getCustomers() {
        return customerService.getCustomers();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CustomerEntity getCustomerById(@PathVariable Integer id) {
        return customerService.getCustomerById(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CustomerEntity updateCustomerById(@PathVariable Integer id, @RequestBody CustomerEntity customer) {
        return customerService.updateCustomerById(id, customer);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCustomerById(@PathVariable Integer id) {
        customerService.deleteCustomerById(id);
    }

    // Define o endpoint para criação (POST) no caminho base /api/v1/customers
    @PostMapping
    // Define o status de retorno como 201 Created (padrão para criação de recursos)
    @ResponseStatus(HttpStatus.CREATED)
    // Recebe o JSON enviado pelo cliente através do corpo da requisição (@RequestBody)
    public CustomerEntity createCustomer(@RequestBody CustomerEntity customer) {
        // Chama o método do serviço para salvar o novo cliente na lista
        return customerService.createCustomer(customer);
    }

}
