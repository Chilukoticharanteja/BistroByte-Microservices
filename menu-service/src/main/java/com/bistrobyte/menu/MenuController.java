package com.bistrobyte.menu;

import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/menu")
public class MenuController {
    private final MenuRepository repo;
    public MenuController(MenuRepository repo){this.repo=repo;}

    @GetMapping
    public List<MenuItem> all(){ return repo.findAll(); }

    @GetMapping("/available")
    public List<MenuItem> available(){ return repo.findByAvailableTrue(); }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> get(@PathVariable Long id){
        return repo.findById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MenuItem> create(@RequestBody MenuItem item){
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuItem> update(@PathVariable Long id, @RequestBody MenuItem data){
        return repo.findById(id).map(item -> {
            item.setName(data.getName());
            item.setCategory(data.getCategory());
            item.setPrice(data.getPrice());
            item.setAvailable(data.isAvailable());
            item.setDescription(data.getDescription());
            return ResponseEntity.ok(repo.save(item));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
