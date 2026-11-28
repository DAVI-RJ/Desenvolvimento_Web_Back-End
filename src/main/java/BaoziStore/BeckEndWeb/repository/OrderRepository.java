package BaoziStore.BeckEndWeb.repository;

import BaoziStore.BeckEndWeb.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
  //boolean existsById(Long id); // validação  
}
