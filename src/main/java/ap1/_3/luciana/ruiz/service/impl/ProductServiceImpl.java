package ap1._3.luciana.ruiz.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ap1._3.luciana.ruiz.model.Product;
import ap1._3.luciana.ruiz.repository.ProductRepository;
import ap1._3.luciana.ruiz.service.ProductService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Autowired
    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public Flux<Product> findAll() {
        return repository.findByActiveTrue();
    }

    @Override
    public Flux<Product> findAllWithInactive() {
        return repository.findAllBy();
    }

    @Override
    public Mono<Product> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public Mono<Product> save(Product product) {
        product.setActive(true);
        return repository.save(product);
    }

    @Override
    public Mono<Product> update(String id, Product product) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setName(product.getName());
                    existing.setDescription(product.getDescription());
                    existing.setPrice(product.getPrice());
                    existing.setStock(product.getStock());
                    existing.setBrand(product.getBrand());
                    existing.setCategory(product.getCategory());
                    existing.setModel(product.getModel());
                    existing.setImageUrl(product.getImageUrl());
                    existing.setColor(product.getColor());
                    existing.setRam(product.getRam());
                    existing.setStorage(product.getStorage());
                    existing.setScreenSize(product.getScreenSize());
                    existing.setActive(product.getActive() != null ? product.getActive() : existing.getActive());
                    return repository.save(existing);
                })
                .switchIfEmpty(Mono.error(new RuntimeException("Producto no encontrado")));
    }

    @Override
    public Mono<Void> deleteLogical(String id) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setActive(false);
                    return repository.save(existing).then();
                })
                .switchIfEmpty(Mono.error(new RuntimeException("Producto no encontrado")));
    }
}