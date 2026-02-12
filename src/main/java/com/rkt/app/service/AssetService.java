package com.rkt.app.service;

import com.rkt.app.dto.requestDto.asset.AssetDto;
import com.rkt.app.dto.requestDto.asset.AssignUserDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;


public interface AssetService {
    public void addNewAsset(AssetDto assetDto);

    public List<?> getAllAsset(String category , String status);

    public void assignUserToAsset(AssignUserDto assignUserDto);

    void unassignUserToAsset(AssignUserDto assignUserDto);

    void updateAsset(AssetDto assetDto);

    List<?> getAllAssetCategory();

    Map<?,?> getStats(String type);

    void processAssetExcel(MultipartFile excelFile);

    Object getAssetHistory(long id);

    List<?> getUserAsset(Long empId);

    ByteArrayInputStream downloadAsset(String category , String status);

    Map<String,List<?>> getUserAssetHistory(long id);

    void assignAssetByTicket(long ticketId, long assetId);

    void sendAssetInfoMailToUsers(List<Long> userIdArray);

    List<Map<String,Object>> getUserDetailsForAsset();
}
