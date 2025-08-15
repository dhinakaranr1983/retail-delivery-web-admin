package com.web.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    private Long idProduct;
    private Long idProductCategory;
    private String nmProduct;
    private String txSlug;
    private String txDescription;
    private String txLongDescription;
    private String txImageUrl;
    private String txThumbnailUrl;
    private BigDecimal nbMaxPrice;
    private BigDecimal nbDiscount;
    private BigDecimal nbSellingPrice;
    private Boolean flActive;
    private Long idUserCreated;
    private LocalDateTime dtCreated;
    private Long idUserUpdated;
    private LocalDateTime dtUpdated;
    private Integer idTenant;
}
