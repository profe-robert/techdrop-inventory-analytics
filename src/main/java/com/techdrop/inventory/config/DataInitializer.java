package com.techdrop.inventory.config;

import com.techdrop.inventory.model.Product;
import com.techdrop.inventory.model.SalesMetric;
import com.techdrop.inventory.repository.ProductRepository;
import com.techdrop.inventory.repository.SalesMetricRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final ProductRepository productRepository;
    private final SalesMetricRepository salesMetricRepository;

    @Bean
    public CommandLineRunner seedFlashSaleCatalog() {
        return args -> {
            if (productRepository.count() == 0) {
                List<Product> initialProducts = List.of(
                        Product.builder()
                                .name("Teclado Mecánico Keychron K2 Pro")
                                .description("Switches táctiles RGB, Bluetooth/USB-C, edición Flash Sale.")
                                .originalPrice(129.99)
                                .flashPrice(79.99)
                                .stock(10)
                                .imageUrl("https://images.unsplash.com/photo-1595225476474-87563907a212?w=500")
                                .build(),
                        Product.builder()
                                .name("Monitor Gamer 27\" 165Hz QHD")
                                .description("Panel IPS 1ms, FreeSync Premium, bordes ultradelgados.")
                                .originalPrice(349.99)
                                .flashPrice(219.99)
                                .stock(3) // Stock bajo intencional para probar alerta <= 2 y rechazo
                                .imageUrl("https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?w=500")
                                .build(),
                        Product.builder()
                                .name("Audífonos Sony WH-1000XM5 ANC")
                                .description("Cancelación activa de ruido líder en industria, 30h batería.")
                                .originalPrice(399.99)
                                .flashPrice(249.99)
                                .stock(5)
                                .imageUrl("https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb?w=500")
                                .build(),
                        Product.builder()
                                .name("Mouse Inalámbrico Logitech G Pro X")
                                .description("Ultraligero 63g, sensor HERO 25K para eSports.")
                                .originalPrice(149.99)
                                .flashPrice(89.99)
                                .stock(2) // Stock crítico desde el inicio
                                .imageUrl("https://images.unsplash.com/photo-1527814050087-3793815479db?w=500")
                                .build()
                );

                List<Product> saved = productRepository.saveAll(initialProducts);

                // Inicializar filas de métricas en 0 para cada producto
                saved.forEach(p -> salesMetricRepository.save(SalesMetric.builder()
                        .productId(p.getId())
                        .productName(p.getName())
                        .unitsSold(0)
                        .totalRevenue(0.0)
                        .lowStockAlert(p.getStock() <= 2)
                        .build()));

                log.info("Catálogo inicial de TechDrop Flash Sales cargado ({} productos).", saved.size());
            }
        };
    }
}