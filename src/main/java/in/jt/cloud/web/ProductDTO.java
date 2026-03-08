package in.jt.cloud.web;

import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    private String name;
    private String description;
    private String category;
    private String brand;
    private String sku;
    private double price;
    private int stock;
    private String rating;
    private List<String> tags;
    private double weight;
}
