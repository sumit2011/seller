package com.catalog.catalog.entity;

import com.catalog.common.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

/**
 * Store entity representing a seller's store
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "stores", uniqueConstraints = {
    @UniqueConstraint(columnNames = "slug"),
    @UniqueConstraint(columnNames = "seller_id")
})
public class Store extends BaseEntity {

    @Column(name = "seller_id", nullable = false, unique = true)
    private UUID sellerId;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "slug", nullable = false, unique = true, length = 255)
    private String slug;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(name = "banner_url", length = 500)
    private String bannerUrl;

    @Column(name = "theme_color", length = 7)
    private String themeColor = "#3B82F6";

    @Column(name = "custom_domain", length = 255)
    private String customDomain;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "is_public")
    private Boolean isPublic = true;
}
