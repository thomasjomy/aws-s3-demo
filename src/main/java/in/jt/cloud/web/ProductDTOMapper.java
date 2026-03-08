package in.jt.cloud.web;

import in.jt.cloud.product.db.ProductEntity;
import in.jt.cloud.product.domain.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductDTOMapper {

    ProductDTO toDTO(Product product);

    Product toDomain(ProductDTO productDTO);

    List<ProductDTO> toDTO(List<Product> products);

    List<Product> toDomain(List<ProductDTO> productDTOS);
}
