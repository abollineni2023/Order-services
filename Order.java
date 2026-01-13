
package com.example.ordersservicejava.model;
import jakarta.persistence.*; import lombok.*; import java.time.LocalDateTime; import java.math.BigDecimal;
@Entity @Data @NoArgsConstructor @AllArgsConstructor @Builder @Table(name="orders")
public class Order {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private String customerEmail; private BigDecimal total; private String status; private LocalDateTime createdAt;
}
