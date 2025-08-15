package com.web.admin.util;

import com.web.admin.dto.ProductCategoryDTO;
import com.web.admin.dto.ProductDTO;
import com.web.admin.dto.common.UserDTO;
import com.web.admin.entity.Product;
import com.web.admin.entity.ProductCategory;
import com.web.admin.entity.User;

public final class MapperUtils {

    private MapperUtils() {}

    public static UserDTO toUserDTO(User user) {
        if (user == null) {
            return null;
        }
        UserDTO dto = new UserDTO();
        dto.setIdUser(user.getIdUser());
        dto.setNmFirst(user.getNmFirst());
        dto.setNmLast(user.getNmLast());
        dto.setIdEmail(user.getIdEmail());
        dto.setNbPhone(user.getNbPhone());
        dto.setUserType(user.getNmUserType());
        dto.setRole(user.getNmRole());
        dto.setAdWork(user.getAdWork());
        dto.setAdHome(user.getAdHome());
        dto.setAdOther(user.getAdOther());
        dto.setFlActive(user.getFlActive());
        dto.setDtCreated(user.getDtCreated());
        dto.setDtUpdated(user.getDtUpdated());
        return dto;
    }

    public static User toUserEntity(UserDTO dto) {
        if (dto == null) {
            return null;
        }
        User user = new User();
        user.setIdUser(dto.getIdUser());
        user.setNmFirst(dto.getNmFirst());
        user.setNmLast(dto.getNmLast());
        user.setIdEmail(dto.getIdEmail());
        user.setNbPhone(dto.getNbPhone());
        user.setNmUserType(dto.getUserType());
        user.setNmRole(dto.getRole());
        user.setAdWork(dto.getAdWork());
        user.setAdHome(dto.getAdHome());
        user.setAdOther(dto.getAdOther());
        user.setFlActive(dto.getFlActive());
        user.setDtCreated(dto.getDtCreated());
        user.setDtUpdated(dto.getDtUpdated());
        return user;
    }

    public static ProductCategoryDTO toProductCategoryDTO(ProductCategory category) {
        if (category == null) {
            return null;
        }
        ProductCategoryDTO dto = new ProductCategoryDTO();
        dto.setIdProductCategory(category.getIdProductCategory());
        dto.setTxCategoryName(category.getTxCategoryName());
        dto.setTxSlug(category.getTxSlug());
        dto.setTxDescription(category.getTxDescription());
        dto.setTxLongDescription(category.getTxLongDescription());
        dto.setTxImageUrl(category.getTxImageUrl());
        dto.setTxThumbnailUrl(category.getTxThumbnailUrl());
        dto.setFlActive(category.getFlActive());
        dto.setIdUserCreated(category.getIdUserCreated());
        dto.setDtCreated(category.getDtCreated());
        dto.setIdUserUpdated(category.getIdUserUpdated());
        dto.setDtUpdated(category.getDtUpdated());
        dto.setIdTenant(category.getIdTenant());
        return dto;
    }

    public static ProductDTO toProductDTO(Product p) {
        if (p == null) {
            return null;
        }
        ProductDTO dto = new ProductDTO();
        dto.setIdProduct(p.getIdProduct());
        dto.setIdProductCategory(p.getIdProductCategory());
        dto.setNmProduct(p.getNmProduct());
        dto.setTxSlug(p.getTxSlug());
        dto.setTxDescription(p.getTxDescription());
        dto.setTxLongDescription(p.getTxLongDescription());
        dto.setTxImageUrl(p.getTxImageUrl());
        dto.setTxThumbnailUrl(p.getTxThumbnailUrl());
        dto.setNbMaxPrice(p.getNbMaxPrice());
        dto.setNbDiscount(p.getNbDiscount());
        dto.setNbSellingPrice(p.getNbSellingPrice());
        dto.setFlActive(p.getFlActive());
        dto.setIdUserCreated(p.getIdUserCreated());
        dto.setDtCreated(p.getDtCreated());
        dto.setIdUserUpdated(p.getIdUserUpdated());
        dto.setDtUpdated(p.getDtUpdated());
        dto.setIdTenant(p.getIdTenant());
        return dto;
    }

    public static Product toProductEntity(ProductDTO dto) {
        if (dto == null) {
            return null;
        }
        Product p = new Product();
        p.setIdProduct(dto.getIdProduct());
        p.setIdProductCategory(dto.getIdProductCategory());
        p.setNmProduct(dto.getNmProduct());
        p.setTxSlug(dto.getTxSlug());
        p.setTxDescription(dto.getTxDescription());
        p.setTxLongDescription(dto.getTxLongDescription());
        p.setTxImageUrl(dto.getTxImageUrl());
        p.setTxThumbnailUrl(dto.getTxThumbnailUrl());
        p.setNbMaxPrice(dto.getNbMaxPrice());
        p.setNbDiscount(dto.getNbDiscount());
        p.setNbSellingPrice(dto.getNbSellingPrice());
        p.setFlActive(dto.getFlActive());
        p.setIdUserCreated(dto.getIdUserCreated());
        p.setDtCreated(dto.getDtCreated());
        p.setIdUserUpdated(dto.getIdUserUpdated());
        p.setDtUpdated(dto.getDtUpdated());
        p.setIdTenant(dto.getIdTenant());
        return p;
    }

    public static ProductCategory toProductCategoryEntity(ProductCategoryDTO dto) {
        if (dto == null) {
            return null;
        }
        ProductCategory c = new ProductCategory();
        c.setIdProductCategory(dto.getIdProductCategory());
        c.setTxCategoryName(dto.getTxCategoryName());
        c.setTxSlug(dto.getTxSlug());
        c.setTxDescription(dto.getTxDescription());
        c.setTxLongDescription(dto.getTxLongDescription());
        c.setTxImageUrl(dto.getTxImageUrl());
        c.setTxThumbnailUrl(dto.getTxThumbnailUrl());
        c.setFlActive(dto.getFlActive());
        c.setIdUserCreated(dto.getIdUserCreated());
        c.setDtCreated(dto.getDtCreated());
        c.setIdUserUpdated(dto.getIdUserUpdated());
        c.setDtUpdated(dto.getDtUpdated());
        c.setIdTenant(dto.getIdTenant());
        return c;
    }
}
