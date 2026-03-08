package in.jt.cloud.web;

import in.jt.cloud.product.ProductService;
import in.jt.cloud.product.domain.Product;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
@Slf4j
public class ProductController {
    private final ProductService service;
    private final ProductDTOMapper productDTOMapper;

    @GetMapping
    public List<ProductDTO> getAllProducts() {
        List<Product> products = service.getAllProducts();
        return productDTOMapper.toDTO(products);
    }

    @PostMapping
    public Product createProduct(@RequestBody ProductDTO productDTO) {
        Product product = productDTOMapper.toDomain(productDTO);
        return service.createProduct(product);
    }

    @PutMapping
    public ProductDTO updateProduct(@RequestBody ProductDTO productDTO) {
        Product product = productDTOMapper.toDomain(productDTO);
        Product savedProduct = service.updateProduct(product);
        return productDTOMapper.toDTO(savedProduct);
    }

    @GetMapping("/{id}")
    public ProductDTO getProduct(@PathVariable String id) {
        Product product = service.getProduct(id);
        return productDTOMapper.toDTO(product);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable String id) {
        service.deleteProduct(id);
    }
}
