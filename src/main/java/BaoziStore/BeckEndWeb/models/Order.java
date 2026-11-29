package BaoziStore.BeckEndWeb.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  @JoinColumn(name = "customer_id", nullable = false)
  private Customer customer;

  @ManyToOne
  @JoinColumn(name = "product_id", nullable = false)
  private Product product;

  private Integer qtd;

  // Construtor obrigatório para o JPA
  public Order() {}

  // Construtor de conveniência
  public Order(Customer customer, Product product, Integer qtd) {
    this.customer = customer;
    this.product = product;
    this.qtd = qtd;
  }

  // getters e setters
  public Long getId() { 
    return id; 
  }

  public void setId(Long id) { 
    this.id = id; 
  }

  public Customer getCustomer() { 
    return customer; 
  }

  public void setCustomer(Customer customer) { 
    this.customer = customer; 
  }

  public Product getProduct() { 
    return product; 
  }

  public void setProduct(Product product) { 
    this.product = product;
  }

  public Integer getQtd() { 
    return qtd; 
  }

  public void setQtd(Integer qtd) {
      this.qtd = qtd; 
  }
}