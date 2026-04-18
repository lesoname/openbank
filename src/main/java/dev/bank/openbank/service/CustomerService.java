package dev.bank.openbank.service;

import dev.bank.openbank.database.model.CustomerEntity;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

    private static final List<CustomerEntity> Customers = new ArrayList<>();

    static {
        Customers.add(CustomerEntity.builder()
                .id(1)
                .role('C')
                .active(true)
                .agencyId("0001")
                .accountId("123456-1")
                .balance(new BigDecimal("1500.50"))
                .name("Joao")
                .lastName("Silva")
                .cpf("12345678901")
                .rg("MG1234567")
                .country("Brazil")
                .state("AL")
                .city("Maceio")
                .district("Ponta Verde")
                .address("Rua A")
                .residenceNumber("101")
                .cep("57000-000")
                .phone("8230000000")
                .cellphone("82999990001")
                .email("joao.silva@email.com")
                .createdAt(LocalDateTime.of(2023, 1, 10, 10, 30))
                .updatedAt(LocalDateTime.of(2023, 6, 15, 14, 20))
                .lastLogin(LocalDateTime.of(2024, 1, 5, 9, 0))
                .build());

        Customers.add(CustomerEntity.builder()
                .id(2)
                .role('C')
                .active(true)
                .agencyId("0001")
                .accountId("123456-2")
                .balance(new BigDecimal("250.75"))
                .name("Maria")
                .lastName("Souza")
                .cpf("23456789012")
                .rg("SP2345678")
                .country("Brazil")
                .state("SP")
                .city("Sao Paulo")
                .district("Centro")
                .address("Rua B")
                .residenceNumber("202")
                .cep("01000-000")
                .phone("1130000000")
                .cellphone("11999990002")
                .email("maria.souza@email.com")
                .createdAt(LocalDateTime.of(2022, 3, 12, 11, 0))
                .updatedAt(LocalDateTime.of(2023, 5, 10, 16, 45))
                .lastLogin(LocalDateTime.of(2024, 2, 1, 8, 15))
                .build());

        Customers.add(CustomerEntity.builder()
                .id(3)
                .role('C')
                .active(true)
                .agencyId("0002")
                .accountId("223456-3")
                .balance(new BigDecimal("9800.00"))
                .name("Carlos")
                .lastName("Oliveira")
                .cpf("34567890123")
                .rg("RJ3456789")
                .country("Brazil")
                .state("RJ")
                .city("Rio de Janeiro")
                .district("Copacabana")
                .address("Av Atlantica")
                .residenceNumber("303")
                .cep("22000-000")
                .phone("2130000000")
                .cellphone("21999990003")
                .email("carlos.oliveira@email.com")
                .createdAt(LocalDateTime.of(2021, 7, 20, 9, 30))
                .updatedAt(LocalDateTime.of(2023, 7, 18, 10, 10))
                .lastLogin(LocalDateTime.of(2024, 3, 10, 12, 0))
                .build());

        Customers.add(CustomerEntity.builder()
                .id(4)
                .role('C')
                .active(false)
                .agencyId("0002")
                .accountId("223456-4")
                .balance(new BigDecimal("0.00"))
                .name("Ana")
                .lastName("Costa")
                .cpf("45678901234")
                .rg("BA4567890")
                .country("Brazil")
                .state("BA")
                .city("Salvador")
                .district("Barra")
                .address("Rua C")
                .residenceNumber("404")
                .cep("40000-000")
                .phone("7130000000")
                .cellphone("71999990004")
                .email("ana.costa@email.com")
                .createdAt(LocalDateTime.of(2020, 5, 5, 13, 0))
                .updatedAt(LocalDateTime.of(2022, 8, 1, 15, 0))
                .lastLogin(LocalDateTime.of(2023, 12, 25, 18, 0))
                .build());

        Customers.add(CustomerEntity.builder()
                .id(5)
                .role('C')
                .active(true)
                .agencyId("0003")
                .accountId("323456-5")
                .balance(new BigDecimal("120.30"))
                .name("Pedro")
                .lastName("Santos")
                .cpf("56789012345")
                .rg("PE5678901")
                .country("Brazil")
                .state("PE")
                .city("Recife")
                .district("Boa Viagem")
                .address("Rua D")
                .residenceNumber("505")
                .cep("51000-000")
                .phone("8130000000")
                .cellphone("81999990005")
                .email("pedro.santos@email.com")
                .createdAt(LocalDateTime.of(2023, 2, 1, 10, 0))
                .updatedAt(LocalDateTime.of(2023, 9, 10, 11, 30))
                .lastLogin(LocalDateTime.of(2024, 1, 20, 14, 0))
                .build());
    }

    public List<CustomerEntity> getCustomers() {
        return Customers;
    }

    public CustomerEntity getCustomerById(Integer id) {
        return Customers.stream()
                .filter(customer -> customer.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public CustomerEntity updateCustomerById(Integer id, CustomerEntity updatedCustomer) {
        CustomerEntity existingCustomer = getCustomerById(id);

        if (existingCustomer != null) {
            existingCustomer.setName(updatedCustomer.getName());
            existingCustomer.setLastName(updatedCustomer.getLastName());
            existingCustomer.setCpf(updatedCustomer.getCpf());
            existingCustomer.setRg(updatedCustomer.getRg());
            existingCustomer.setEmail(updatedCustomer.getEmail());
            existingCustomer.setPhone(updatedCustomer.getPhone());
            existingCustomer.setCellphone(updatedCustomer.getCellphone());
            existingCustomer.setAddress(updatedCustomer.getAddress());
            existingCustomer.setCity(updatedCustomer.getCity());
            existingCustomer.setState(updatedCustomer.getState());
            existingCustomer.setDistrict(updatedCustomer.getDistrict());
            existingCustomer.setCep(updatedCustomer.getCep());
            existingCustomer.setResidenceNumber(updatedCustomer.getResidenceNumber());
            existingCustomer.setCountry(updatedCustomer.getCountry());
            existingCustomer.setActive(updatedCustomer.isActive());
            existingCustomer.setRole(updatedCustomer.getRole());
            existingCustomer.setBalance(updatedCustomer.getBalance());
            existingCustomer.setAgencyId(updatedCustomer.getAgencyId());
            existingCustomer.setAccountId(updatedCustomer.getAccountId());
            existingCustomer.setUpdatedAt(LocalDateTime.now());
        }

        return existingCustomer;
    }

    public void deleteCustomerById(Integer id) {
        Customers.removeIf(customer -> customer.getId().equals(id));
    }

    // Método para criar um novo cliente na lista estática
    public CustomerEntity createCustomer(CustomerEntity newCustomer) {
        // Encontra o maior ID atual na lista e soma 1 para gerar o novo ID
        // Se a lista estiver vazia, começa com o ID 1
        Integer nextId = Customers.stream()
                .mapToInt(CustomerEntity::getId)
                .max()
                .orElse(0) + 1;

        // Atribui o novo ID gerado ao objeto do cliente
        newCustomer.setId(nextId);

        // Define a data de criação como o momento atual
        newCustomer.setCreatedAt(LocalDateTime.now());

        // Define a data de atualização também como o momento atual (inicialmente são iguais)
        newCustomer.setUpdatedAt(LocalDateTime.now());

        // Adiciona o novo cliente à nossa lista estática ("banco de dados" temporário)
        Customers.add(newCustomer);

        // Retorna o objeto do cliente já com o ID e as datas preenchidas
        return newCustomer;
    }
}
