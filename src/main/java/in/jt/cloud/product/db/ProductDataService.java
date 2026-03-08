package in.jt.cloud.product.db;

import in.jt.cloud.product.domain.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ProductDataService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductDataService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public Product createProduct(Product product) {
        ProductEntity productEntity = productMapper.toEntity(product);
        ProductEntity savedEntity = productRepository.save(productEntity);
        return productMapper.toDomain(savedEntity);
    }

    public Product getProduct(String id) {
        ProductEntity productEntity = productRepository.findById(id);
        return productMapper.toDomain(productEntity);
    }

    public List<Product> getAllProducts() {
        List<ProductEntity> productEntities = productRepository.findAll();
        return productMapper.toDomain(productEntities);
    }

    public Product updateProduct(Product product) {
        // DynamoDB putItem replaces existing
        ProductEntity productEntity = productMapper.toEntity(product);
        ProductEntity savedEntity = productRepository.save(productEntity);
        return productMapper.toDomain(savedEntity);
    }

    public void deleteProduct(String id) {
        productRepository.deleteById(id);
    }

}
