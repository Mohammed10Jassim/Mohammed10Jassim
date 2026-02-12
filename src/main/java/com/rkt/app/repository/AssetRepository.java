package com.rkt.app.repository;

import com.rkt.app.entity.AssetEntity;
import com.rkt.app.enums.AssetStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface AssetRepository extends JpaRepository<AssetEntity, Long> {
    boolean existsByCode(String code);

    @Override
    Optional<AssetEntity> findById(Long aLong);

    @Query(value = "SELECT DISTINCT category FROM asset", nativeQuery = true)
    List<String> findAllDistinctCategory();


    boolean existsBySerial(String serial);

    List<AssetEntity> findByCategoryEntity_CategoryLikeIgnoreCase(String category);

//    @Query(value = """
//            SELECT c.category AS category,a.status AS status,COUNT(*) AS Count
//            FROM asset a
//            JOIN category c ON a.category_entity_id = c.id
//            GROUP BY c.category, a.status;
//            """,nativeQuery = true)
//    List<Object[]> getAssetStats();

    @Query(value = """
            SELECT c.category AS category, a.status AS status,COUNT(a.category_entity_id) AS Count
            FROM asset a
            right JOIN category c ON a.category_entity_id = c.id
            where c.type like ?1
            GROUP BY c.category, a.status;
            """, nativeQuery = true)
    List<Object[]> getAssetStats(String type);

    List<AssetEntity> findByCategoryEntity_CategoryLikeIgnoreCaseAndStatusIgnoreCase(String category, String status);

//    List<AssetEntity> findByCategoryEntity_CategoryLikeIgnoreCaseAndStatus(String category, AssetStatus status);


    List<AssetEntity> findByUserEntity_EmployeeEntity_EmpId(long empId);

    @Query(value = """
            SELECT u.name,e.emp_id,a.issued_at, a.location,a.country, c.category,
            a.code, a.status,a.model,a.manufacturer,a.serial,a.memory,
            a.hdd,a.cpu,a.operating_system, a.vendor_name,a.purchase_date,a.cost,
            a.accessories,a.remarks, a.warranty_expired_date,a.warranty_amc_status
            FROM asset a
            right JOIN category c ON a.category_entity_id = c.id
            left join users u on a.user_entity_id = u.id
            left join employee e  on u.id = e.user_id
            where c.category like ?1 and a.status like ?2
            order by e.emp_id
            """, nativeQuery = true)
    List<Object[]> getAllAssetByCategoryWithStatus(String category, String status);

    @Query(value = """
            SELECT u.name,e.emp_id,a.issued_at, a.location,a.country, c.category,
            a.code, a.status,a.model,a.manufacturer,a.serial,a.memory,
            a.hdd,a.cpu,a.operating_system, a.vendor_name,a.purchase_date,a.cost,
            a.accessories,a.remarks, a.warranty_expired_date,a.warranty_amc_status
            FROM asset a
            right JOIN category c ON a.category_entity_id = c.id
            left join users u on a.user_entity_id = u.id
            left join employee e  on u.id = e.user_id
            where c.category like ?1 
            order by a.status ,e.emp_id
            """, nativeQuery = true)
    List<Object[]> getAllAssetByCategory(String category);

    @Query(value = """
            select c.category, a.code, a.serial, a.model, DATE_FORMAT(a.issued_at, '%d-%m-%Y') AS assigned_date from asset a
            join users u on a.user_entity_id = u.id
            join employee e on e.user_id = u.id
            join category c on c.id = a.category_entity_id
            where e.emp_id=?1
            """, nativeQuery = true)
    List<Object[]> getUserCurrentAssetList(long id);

    @Query(value = """
            SELECT u.email,c.category,a.code, a.serial, a.model,a.cpu,a.hdd \s
            from asset a
            join category c
            on a.category_entity_id = c.id
            join users u\s
            on a.user_entity_id = u.id
            where user_entity_id in (:userIds)
            """ , nativeQuery = true)
    List<Map<String,Object>> getAssetInfo(@Param("userIds") List<Long> userIds);

    @Query(value = """
            select u.id, e.emp_id, e.name, DATE_FORMAT(u.last_asset_ack_sent, '%d-%m-%Y') as last_ack_sent
            from users u
            join employee e
            on u.id = e.user_id
            where u.status = 1
            order by e.name
            """, nativeQuery = true)
    List<Map<String, Object>> getUserDetailsForAsset();
}
