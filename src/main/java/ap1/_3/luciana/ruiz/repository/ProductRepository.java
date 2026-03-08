package ap1._3.luciana.ruiz.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import ap1._3.luciana.ruiz.model.Product;
import reactor.core.publisher.Flux;

public interface ProductRepository extends ReactiveMongoRepository<Product, String> {
    // Busca todos los productos activos (para eliminación lógica)
    Flux<Product> findByActiveTrue();

    // Opcional: busca todos los productos, incluyendo inactivos
    Flux<Product> findAllBy();
}