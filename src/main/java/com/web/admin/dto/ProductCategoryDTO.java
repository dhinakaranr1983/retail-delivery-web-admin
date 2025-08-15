package com.web.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductCategoryDTO {
    private Long idProductCategory;
    private String txCategoryName;
    private String txSlug;
    private String txDescription;
    private String txLongDescription;
    private String txImageUrl;
    private String txThumbnailUrl;
    private Boolean flActive;
    private Long idUserCreated;
    private LocalDateTime dtCreated;
    private Long idUserUpdated;
    private LocalDateTime dtUpdated;
    private Integer idTenant;
}
