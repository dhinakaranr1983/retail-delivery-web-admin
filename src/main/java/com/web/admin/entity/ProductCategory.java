package com.web.admin.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tbl_product_category")
public class ProductCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_product_category", columnDefinition = "serial")
    private Long idProductCategory;

    @NotBlank(message = "Category name is required")
    @Size(max = 100, message = "Category name cannot exceed 100 characters")
    @Column(name = "tx_category_name", nullable = false, length = 100)
    private String txCategoryName;

    @NotBlank(message = "Slug is required")
    @Size(max = 120, message = "Slug cannot exceed 120 characters")
    @Column(name = "tx_slug", nullable = false, length = 120)
    private String txSlug;

    @Size(max = 1000, message = "Description cannot exceed 1000 characters")
    @Column(name = "tx_description", length = 1000)
    private String txDescription;

    @Size(max = 4000, message = "Long description cannot exceed 4000 characters")
    @Column(name = "tx_long_description", length = 4000)
    private String txLongDescription;

    @Size(max = 255, message = "Image URL cannot exceed 255 characters")
    @Column(name = "tx_image_url", length = 255)
    private String txImageUrl;

    @Size(max = 255, message = "Thumbnail URL cannot exceed 255 characters")
    @Column(name = "tx_thumbnail_url", length = 255)
    private String txThumbnailUrl;

    @Column(name = "fl_active", nullable = false)
    private Boolean flActive = true;

    @Column(name = "id_user_created")
    private Long idUserCreated;

    @Column(name = "dt_created", nullable = false, updatable = false)
    private LocalDateTime dtCreated;

    @Column(name = "id_user_updated")
    private Long idUserUpdated;

    @Column(name = "dt_updated", nullable = false)
    private LocalDateTime dtUpdated;

    @Column(name = "id_tenant")
    private Integer idTenant;

    @PrePersist
    protected void onCreate() {
        dtCreated = LocalDateTime.now();
        dtUpdated = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        dtUpdated = LocalDateTime.now();
    }
}
