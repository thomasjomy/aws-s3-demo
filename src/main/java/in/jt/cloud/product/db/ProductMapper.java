package in.jt.cloud.product.db;

import in.jt.cloud.product.domain.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductEntity toEntity(Product product);

    Product toDomain(ProductEntity productEntity);

    List<ProductEntity> toEntity(List<Product> products);

    List<Product> toDomain(List<ProductEntity> productEntities);
}
