package com.bistrobyte.menu;

import jakarta.persistence.*;

@Entity
@Table(name="menu_items")
public class MenuItem {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false) private String name;
    @Column(nullable=false) private String category;
    @Column(nullable=false) private Double price;
    @Column(nullable=false) private boolean available = true;
    private String description;

    public MenuItem() {}
    public Long getId(){return id;}
    public String getName(){return name;}
    public String getCategory(){return category;}
    public Double getPrice(){return price;}
    public boolean isAvailable(){return available;}
    public String getDescription(){return description;}
    public void setId(Long id){this.id=id;}
    public void setName(String name){this.name=name;}
    public void setCategory(String category){this.category=category;}
    public void setPrice(Double price){this.price=price;}
    public void setAvailable(boolean available){this.available=available;}
    public void setDescription(String description){this.description=description;}
}
