package in.jt.cloud.product;

import in.jt.cloud.product.db.ProductDataService;
import in.jt.cloud.product.domain.Product;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    private final ProductDataService productDataService;

    public Product createProduct(Product product) {
        return productDataService.createProduct(product);
    }

    public Product getProduct(String id) {
        return productDataService.getProduct(id);
    }

    public List<Product> getAllProducts() {
        return productDataService.getAllProducts();
    }

    public Product updateProduct(Product product) {
        return productDataService.updateProduct(product); // DynamoDB putItem replaces existing
    }

    public void deleteProduct(String id) {
        productDataService.deleteProduct(id);
    }
}
