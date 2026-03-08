package ap1._3.luciana.ruiz.service;

import ap1._3.luciana.ruiz.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {
    // Devuelve solo productos activos por defecto
    Flux<Product> findAll();
    
    // Opcional: devuelve todos, incluyendo inactivos
    Flux<Product> findAllWithInactive();
    
    Mono<Product> findById(String id);
    
    Mono<Product> save(Product product);
    
    Mono<Product> update(String id, Product product);
    
    // Eliminación lógica (cambia active a false)
    Mono<Void> deleteLogical(String id);
}