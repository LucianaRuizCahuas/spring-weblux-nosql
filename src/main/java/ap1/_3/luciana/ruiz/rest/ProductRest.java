package ap1._3.luciana.ruiz.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ap1._3.luciana.ruiz.model.Product;
import ap1._3.luciana.ruiz.service.ProductService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/v1/api/product")
@Tag(name = "Productos", description = "API para gestionar productos tecnológicos")
public class ProductRest {

    private final ProductService productService;

    @Autowired
    public ProductRest(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    @Operation(summary = "Obtener todos los productos activos", 
               description = "Retorna una lista de todos los productos que están activos en el sistema")
    @ApiResponse(responseCode = "200", description = "Lista de productos obtenida exitosamente")
    public Flux<Product> findAll() {
        return productService.findAll();
    }

    @GetMapping("/inactive")
    @Operation(summary = "Obtener todos los productos", 
               description = "Retorna una lista de todos los productos, incluyendo los inactivos")
    @ApiResponse(responseCode = "200", description = "Lista completa de productos obtenida exitosamente")
    public Flux<Product> findAllWithInactive() {
        return productService.findAllWithInactive();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID", 
               description = "Retorna un producto específico buscando por su identificador único")
    @Parameter(name = "id", description = "Identificador único del producto", required = true)
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Producto encontrado"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public Mono<Product> findById(@PathVariable String id) {
        return productService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Crear nuevo producto", 
               description = "Crea un nuevo producto en la base de datos y lo marca como activo")
    @ApiResponse(responseCode = "200", description = "Producto creado exitosamente")
    public Mono<Product> save(@RequestBody Product product) {
        return productService.save(product);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto", 
               description = "Actualiza los datos de un producto existente por su ID")
    @Parameter(name = "id", description = "Identificador único del producto", required = true)
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Producto actualizado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public Mono<Product> update(@PathVariable String id, @RequestBody Product product) {
        return productService.update(id, product);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto", 
               description = "Marca el producto como inactivo en la base de datos (eliminación lógica)")
    @Parameter(name = "id", description = "Identificador único del producto", required = true)
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Producto marcado como inactivo exitosamente"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public Mono<ResponseEntity<Void>> delete(@PathVariable String id) {
        return productService.deleteLogical(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()))
                .onErrorResume(e -> Mono.just(ResponseEntity.notFound().<Void>build()));
    }
}
