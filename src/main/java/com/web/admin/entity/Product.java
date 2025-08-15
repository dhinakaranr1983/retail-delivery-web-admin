package com.web.admin.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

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

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tbl_product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_product", columnDefinition = "serial")
    private Long idProduct;

    @Column(name = "id_product_category")
    private Long idProductCategory;

    @NotBlank
    @Size(max = 150)
    @Column(name = "nm_product", nullable = false, length = 150)
    private String nmProduct;

    @NotBlank
    @Size(max = 120)
    @Column(name = "tx_slug", nullable = false, length = 120)
    private String txSlug;

    @Size(max = 1000)
    @Column(name = "tx_description", length = 1000)
    private String txDescription;

    @Size(max = 4000)
    @Column(name = "tx_long_description", length = 4000)
    private String txLongDescription;

    @Size(max = 255)
    @Column(name = "tx_image_url", length = 255)
    private String txImageUrl;

    @Size(max = 255)
    @Column(name = "tx_thumbnail_url", length = 255)
    private String txThumbnailUrl;

    @Column(name = "nb_max_price", precision = 10, scale = 2)
    private BigDecimal nbMaxPrice;

    @Column(name = "nb_discount", precision = 10, scale = 2)
    private BigDecimal nbDiscount;

    @Column(name = "nb_selling_price", precision = 10, scale = 2)
    private BigDecimal nbSellingPrice;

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
