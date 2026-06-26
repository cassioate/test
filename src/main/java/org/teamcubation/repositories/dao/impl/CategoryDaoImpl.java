package org.teamcubation.repositories.dao.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import org.teamcubation.repositories.dao.CategoryDao;

@Repository
public class CategoryDaoImpl implements CategoryDao {

    @PersistenceContext
    private EntityManager entityManager;

    public String findVendorId(String lifnr) {
        StringBuilder hql = new StringBuilder();
        hql.append("SELECT DISTINCT VENDOR_ID FROM FDSPPRD.PS_IFO_XREF where VENDOR_ID <> ' ' AND SAP_LIFNR = :LIFNR");

        final Query query = entityManager.createNativeQuery(hql.toString());

        query.setParameter("LIFNR", lifnr);
        return query.getSingleResult().toString();
    }

    @Override
    public void updateManufacturerFlag(String vendorID, String categoryCd, String categoryId) {
        String hql = """
                    UPDATE FDSPPRD.PS_ITM_VENDOR_LOC A SET USE_STD_LEAD_TIME='Y', PRICE_CAN_CHANGE = 'Y'
                    	WHERE A.SETID = 'GERAL'
                    		AND A.VENDOR_ID = :vendorID
                    		AND EXISTS (SELECT 'X' FROM FDSPPRD.PS_DSP_CAT_VNDR_RG
                    					WHERE SETID = A.SETID
                    					AND CATEGORY_TYPE = 'PSF'
                    					AND CATEGORY_CD = :categoryCd
                    					AND CATEGORY_ID = :categoryId
                    					AND VENDOR_SETID = A.VENDOR_SETID
                    					AND VENDOR_ID = A.VENDOR_ID
                    					AND VNDR_LOC = A.VNDR_LOC)
                    """;

        Query query = entityManager.createNativeQuery(hql);

        query.setParameter("categoryCd", categoryCd);
        query.setParameter("categoryId", categoryId);
        query.setParameter("vendorID", vendorID);

        query.executeUpdate();
    }

}