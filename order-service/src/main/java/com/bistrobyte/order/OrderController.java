package com.bistrobyte.order;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository repo;
    private final WebClient.Builder webClient;

    public OrderController(OrderRepository repo, WebClient.Builder webClient) {
        this.repo=repo; this.webClient=webClient;
    }

    public record CreateOrderRequest(Long userId, Long menuItemId, Integer quantity) {}
    public record MenuItemResponse(Long id, String name, String category, Double price,
                                    boolean available, String description) {}

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateOrderRequest req) {
        if (req.userId() == null || req.menuItemId() == null || req.quantity() == null || req.quantity() < 1) {
            return ResponseEntity.badRequest().body("userId, menuItemId and positive quantity are required");
        }

        MenuItemResponse menu = webClient.build()
                .get()
                .uri("http://menu-service/api/menu/{id}", req.menuItemId())
                .retrieve()
                .bodyToMono(MenuItemResponse.class)
                .block();

        if (menu == null || !menu.available()) {
            return ResponseEntity.badRequest().body("Menu item is unavailable");
        }

        OrderEntity order = new OrderEntity();
        order.setUserId(req.userId());
        order.setMenuItemId(req.menuItemId());
        order.setQuantity(req.quantity());
        order.setUnitPrice(menu.price());
        order.setTotalPrice(menu.price() * req.quantity());
        order.setStatus("PLACED");
        order.setCreatedAt(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(order));
    }

    @GetMapping
    public List<OrderEntity> all() { return repo.findAll(); }

    @GetMapping("/user/{userId}")
    public List<OrderEntity> byUser(@PathVariable Long userId) {
        return repo.findByUserId(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderEntity> get(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<OrderEntity> status(@PathVariable Long id, @RequestParam String value) {
        return repo.findById(id).map(order -> {
            order.setStatus(value.toUpperCase());
            return ResponseEntity.ok(repo.save(order));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
