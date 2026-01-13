
package com.example.ordersservicejava.web;
import com.example.ordersservicejava.model.Order; import com.example.ordersservicejava.repo.OrderRepo;
import org.springframework.data.domain.*; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
@RestController @RequestMapping("/api/orders")
public class OrderController {
  private final OrderRepo repo; public OrderController(OrderRepo repo){ this.repo = repo; }
  @GetMapping public ResponseEntity<Page<Order>> list(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size){
    return ResponseEntity.ok(repo.findAll(PageRequest.of(page, size, Sort.by("createdAt").descending())));
  }
  @PostMapping public ResponseEntity<Order> create(@RequestBody Order o){
    o.setId(null); o.setCreatedAt(LocalDateTime.now()); if(o.getStatus()==null) o.setStatus("NEW"); return ResponseEntity.ok(repo.save(o));
  }
  @PatchMapping("/{id}/status") public ResponseEntity<Order> updateStatus(@PathVariable Long id, @RequestParam String status){
    Order o = repo.findById(id).orElseThrow(); o.setStatus(status); return ResponseEntity.ok(repo.save(o));
  }
}
