package com.rkt.app.repository;

import com.rkt.app.entity.AssetEntity;
import com.rkt.app.entity.AssetHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AssetHistoryRepository extends JpaRepository<AssetHistoryEntity,Long> {
    List<AssetHistoryEntity> findByAssetEntity_Id(long id);

    List<AssetHistoryEntity> findByEmpId(long empId);

    @Query(value = """
            select c.category, a.code, a.serial, a.model, DATE_FORMAT(ah.assigned_date, '%d-%m-%Y') AS assigned_date,DATE_FORMAT(ah.return_date, '%d-%m-%Y') AS return_date from asset_history ah
            join asset a on a.id = ah.asset_entity_id
            join category c on a.category_entity_id = c.id
            where ah.emp_id = ?1
            """, nativeQuery = true)
    List<Object []> getUserPastAssetList(long id);
}
