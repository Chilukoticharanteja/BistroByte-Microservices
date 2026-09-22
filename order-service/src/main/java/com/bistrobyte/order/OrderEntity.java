package com.bistrobyte.order;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="orders")
public class OrderEntity {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false) private Long userId;
    @Column(nullable=false) private Long menuItemId;
    @Column(nullable=false) private Integer quantity;
    @Column(nullable=false) private Double unitPrice;
    @Column(nullable=false) private Double totalPrice;
    @Column(nullable=false) private String status;
    @Column(nullable=false) private LocalDateTime createdAt;

    public OrderEntity() {}
    public Long getId(){return id;}
    public Long getUserId(){return userId;}
    public Long getMenuItemId(){return menuItemId;}
    public Integer getQuantity(){return quantity;}
    public Double getUnitPrice(){return unitPrice;}
    public Double getTotalPrice(){return totalPrice;}
    public String getStatus(){return status;}
    public LocalDateTime getCreatedAt(){return createdAt;}
    public void setId(Long id){this.id=id;}
    public void setUserId(Long userId){this.userId=userId;}
    public void setMenuItemId(Long menuItemId){this.menuItemId=menuItemId;}
    public void setQuantity(Integer quantity){this.quantity=quantity;}
    public void setUnitPrice(Double unitPrice){this.unitPrice=unitPrice;}
    public void setTotalPrice(Double totalPrice){this.totalPrice=totalPrice;}
    public void setStatus(String status){this.status=status;}
    public void setCreatedAt(LocalDateTime createdAt){this.createdAt=createdAt;}
}
