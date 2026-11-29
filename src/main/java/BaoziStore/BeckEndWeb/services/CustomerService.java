package BaoziStore.BeckEndWeb.services;

import BaoziStore.BeckEndWeb.models.Customer;
import BaoziStore.BeckEndWeb.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service 
public class CustomerService {
  private final CustomerRepository repository;

  // Construtor 
  public CustomerService(CustomerRepository repository){
    this.repository = repository; 
  } 

  public List<Customer> listAll(){
    return repository.findAll(); 
  }

  public Customer findById(Long id){
    return repository.findById(id)
    .orElseThrow(() -> new RuntimeException("Customer not found: " + id));
  }
  // Cria o cliente aparti do corpo da requisição. 
  public Customer save(Customer data){
    return repository.save(data); 
  }
  // Exclusão de cliente
  public void destroy(Long id){
    if (!repository.existsById(id)) {
      throw new RuntimeException("Customer not found: " + id);
    }
    repository.deleteById(id); 
  }
}
