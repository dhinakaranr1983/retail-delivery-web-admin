package com.web.admin.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * Customer entity representing the customer table
 * Follows naming convention: names prefixed with 'nm', IDs prefixed with 'id'
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tbl_user")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user", columnDefinition = "serial")
    private Long idUser;
    
    @NotBlank(message = "First name is required")
    @Size(max = 50, message = "First name cannot exceed 50 characters")
    @Column(name = "nm_first", nullable = false, length = 50)
    private String nmFirst;
    
    @NotBlank(message = "Last name is required")
    @Size(max = 50, message = "Last name cannot exceed 50 characters")
    @Column(name = "nm_last", nullable = false, length = 50)
    private String nmLast;

    @Size(max = 50, message = "User type cannot exceed 50 characters")
    @Column(name = "nm_user_type", length = 50)
    private String nmUserType;

    @Size(max = 50, message = "Role cannot exceed 50 characters")
    @Column(name = "nm_role", length = 50)
    private String nmRole;

    @Size(max = 255, message = "Work address cannot exceed 255 characters")
    @Column(name = "ad_work", length = 255)
    private String adWork;

    @Size(max = 255, message = "Home address cannot exceed 255 characters")
    @Column(name = "ad_home", length = 255)
    private String adHome;

    @Size(max = 255, message = "Other address cannot exceed 255 characters")
    @Column(name = "ad_other", length = 255)
    private String adOther;

    @Column(name = "id_tenant")
    private Integer idTenant;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Size(max = 100, message = "Email cannot exceed 100 characters")
    @Column(name = "id_email", nullable = false, length = 100, unique = true)
    private String idEmail;
    
    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10,15}$", message = "Phone number should be 10-15 digits")
    @Column(name = "nb_phone", nullable = false, length = 15)
    private String nbPhone;
    
    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 255, message = "Password must be between 8 and 255 characters")
    @Column(name = "tx_password", nullable = false, length = 255)
    private String txPassword;
    
    @Size(max = 6, message = "Recent OTP cannot exceed 6 characters")
    @Column(name = "nb_recent_otp", length = 6)
    private String nbRecentOtp;
    
    @Column(name = "dt_created", nullable = false, updatable = false)
    private LocalDateTime dtCreated;
    
    @Column(name = "dt_updated", nullable = false)
    private LocalDateTime dtUpdated;
    
    @Column(name = "fl_active", nullable = false)
    private Boolean flActive = true;
    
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
