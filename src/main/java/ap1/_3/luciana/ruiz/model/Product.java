package ap1._3.luciana.ruiz.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "product")
public class Product {

    @Id
    private String id;

    private String name;              // 1 - Nombre del producto (ej: "iPhone 15 Pro")
    private String description;       // 2 - Descripción detallada
    private Double price;             // 3 - Precio actual (en soles o dólares)
    private Integer stock;            // 4 - Cantidad disponible
    private String brand;             // 5 - Marca (Apple, Samsung, Sony, etc.)
    private String category;          // 6 - Categoría (Smartphone, Laptop, Accesorios, etc.)
    private String model;             // 7 - Modelo específico (ej: A2890)
    private String imageUrl;          // 8 - URL de la imagen principal (para mostrar en frontend)
    
    // Campos extra útiles para productos tech (opcionales pero recomendados)
    private String color;             // Color disponible
    private Integer ram;              // RAM en GB
    private Integer storage;          // Almacenamiento en GB
    private Double screenSize;        // Tamaño de pantalla en pulgadas
    private Boolean active = true;    // Para soft delete o disponibilidad
}