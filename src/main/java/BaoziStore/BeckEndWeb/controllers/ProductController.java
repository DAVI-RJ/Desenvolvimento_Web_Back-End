package BaoziStore.BeckEndWeb.controllers;

import BaoziStore.BeckEndWeb.models.Product;
import BaoziStore.BeckEndWeb.services.ProductService;
import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.DeleteMapping;


import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RestController 
@RequestMapping("/produtos")
public class ProductController {
  
  private final ProductService service;

  public ProductController(ProductService service){
    this.service = service;
  }

  @GetMapping 
  public List<Product> list(){
    return service.listAll();
  }

  @GetMapping("/{id}")
  public Product findById(@PathVariable Long id) {
    return service.findById(id);
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Product create(@RequestBody Product data) {
    data.setId(null);
    return service.save(data);
  }

  @PatchMapping("/{id}/stock/decrease")
  public Product decreaseStock(@PathVariable Long id, @RequestParam int qty) {
    return service.decreaseStock(id, qty);
  }

  @PatchMapping("/{id}/stock/increase")
  public Product increaseStock(@PathVariable Long id, @RequestParam int qty) {
    return service.increaseStock(id, qty);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void destroy(@PathVariable Long id) {
    service.destroy(id);
  }
}
