package in.jt.cloud.product.domain;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@ToString
@Builder
public class ProductReview {
    private String rating;
    private String comment;
    private LocalDateTime reviewDateTime;
    private String reviewerName;
    private String reviewerEmail;
}
