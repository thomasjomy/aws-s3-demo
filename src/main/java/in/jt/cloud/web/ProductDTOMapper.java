package in.jt.cloud.web;

import in.jt.cloud.product.db.ProductEntity;
import in.jt.cloud.product.domain.Category;
import in.jt.cloud.product.domain.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductDTOMapper {

    @Mapping(source = "category", target = "category", qualifiedByName = "categoryToCategoryName")
    ProductDTO toDTO(Product product);

    @Mapping(source = "category", target = "category", qualifiedByName = "categoryNameToCategory")
    Product toDomain(ProductDTO productDTO);


    List<ProductDTO> toDTO(List<Product> products);


    List<Product> toDomain(List<ProductDTO> productDTOS);

    @Named("categoryNameToCategory")
    public static Category categoryNameToCategory(String categoryName) {
        return new Category(categoryName);
    }

    @Named("categoryToCategoryName")
    public static String categoryToCategoryName(Category category) {
        return category.getName();
    }
}
