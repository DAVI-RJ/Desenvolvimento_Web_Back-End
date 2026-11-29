package BaoziStore.BeckEndWeb.services;

import BaoziStore.BeckEndWeb.models.*;
import BaoziStore.BeckEndWeb.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service 
public class OrderService {
  
  private final OrderRepository orderRepository; 
  private final CustomerRepository customerRepository;
  private final ProductRepository productRepository;  

  // Construtor
  public OrderService(OrderRepository orderRepository,                  CustomerRepository customerRepository,                   ProductRepository productRepository) {
    this.orderRepository = orderRepository; 
    this.customerRepository = customerRepository;
    this.productRepository = productRepository;
  }

  public List<Order> listAll(){
      return orderRepository.findAll(); 
  }

  public Order findById(Long id){
    return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Pedido não encontrado com o ID: " + id));
  }
  // Criar pedidos
  public Order save(Long customerId, Long productId, Integer qtd){
    Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new RuntimeException("Cliente não encontrado com o ID: " + customerId));

    Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Produto não encontrado com o ID: " + productId));
    
    if (qtd == null || qtd <= 0) {
      throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
    }
    
    Order order = new Order(customer, product, qtd);

    return orderRepository.save(order);
  }

  // Exclusão de pedidos
  public void destroy(Long id){
    if(!orderRepository.existsById(id)){
      throw new IllegalArgumentException("Pedido com o Id:" + id + "não existe.");
    }
    return orderRepository.deleteById(id); 
  } 
}