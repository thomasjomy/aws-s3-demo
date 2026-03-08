package in.jt.cloud.product.domain;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

@Getter
@Builder
@ToString
@EqualsAndHashCode
public class Product {
    private String id;
    private ProductMetadata productMetadata;
    private String name;
    private Category category;
    private List<String> productTags;
    private double price;
    private String rating;
    private double discountPercentage;
    private int stock;
    private AvailabilityStatus availabilityStatus;
    private ReturnPolicy returnPolicy;
    private Dimension dimension;

}
