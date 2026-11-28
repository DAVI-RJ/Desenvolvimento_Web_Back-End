package BaoziStore.BeckEndWeb.services;

import BaoziStore.BeckEndWeb.exception.BusinessException;
import BaoziStore.BeckEndWeb.exception.InsufficientStockException;
import BaoziStore.BeckEndWeb.models.Product;
import BaoziStore.BeckEndWeb.repository.ProductRepository;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.List;

@Service 
public class ProductService {
  private final ProductRepository repository; 

  public ProductService (ProductRepository repository) {
    this.repository = repository;
  }

  public List<Product> listAll(){
    return repository.findAll(); 
  }

  public Product findById(Long id){
    return repository.findById(id)
    .orElseThrow(() -> new RuntimeException("Product not found: " + id));
  }

  @Transactional
  public Product save(Product data) {
    if (data.getStock() == null || data.getStock() < 0){
      throw new BusinessException("Estoque não pode ser negativo");
    }
    syncStatusWithStock(data);
    return repository.save(data);
  }

  // Baixa de estoque 
  @Transactional
  public Product decreaseStock(Long id, int qty) {
    Product p = findById(id);
    if (qty <= 0) {
      throw new BusinessException("Quantidade inválida");
    }
    if (p.getStock() < qty) {
      throw new InsufficientStockException(id);
    }

    p.setStock(p.getStock() - qty);
    syncStatusWithStock(p);      
    return repository.save(p);
  }

  // Reposição (entrada de mercadoria)
  @Transactional
  public Product increaseStock(Long id, int qty) {
    Product p = findById(id);
    if (qty <= 0) throw new BusinessException("Quantidade inválida");

    p.setStock(p.getStock() + qty);
    syncStatusWithStock(p);      
    return repository.save(p);
  }

  // Soft delete: zera estoque, desativa, mantém registro
  @Transactional 
  public void destroy(Long id) {
    if (!repository.existsById(id)) {
      throw new RuntimeException("Prouct not found: " + id);
    }
    Product p = findById(id);
    p.setStock(0);
    p.setStatus(false);
    repository.save(p);         
  }

  private void syncStatusWithStock(Product product) {
    product.setStatus(product.getStock() != null && product.getStock() > 0);
  }
}
