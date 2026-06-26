package org.teamcubation.repositories.dao;

public interface CategoryDao {

    String findVendorId(String lifnr);
    void updateManufacturerFlag(String vendorID, String categoryCd, String categoryId);

}
