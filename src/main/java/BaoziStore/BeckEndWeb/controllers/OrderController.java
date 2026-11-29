package BaoziStore.BeckEndWeb.controllers;

import BaoziStore.BeckEndWeb.models.Order;
import BaoziStore.BeckEndWeb.services.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; // todos métodos

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

  private final OrderService orderService;

  public OrderController(OrderService orderService) {
      this.orderService = orderService;
  }

  @GetMapping
  public ResponseEntity<List<Order>> listAll() {
      return ResponseEntity.ok(orderService.listAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Order> findById(@PathVariable Long id) {
    return ResponseEntity.ok(orderService.findById(id));
  }

  
  @PostMapping
  public ResponseEntity<Order> create(
    @RequestParam Long customerId,
    @RequestParam Long productId,
    @RequestParam Integer qtd) {
    Order order = orderService.save(customerId, productId, qtd);
    return ResponseEntity.status(HttpStatus.CREATED).body(order);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> destroy(@PathVariable Long id) {
    orderService.destroy(id);
    return ResponseEntity.noContent().build();
  }
}