package com.rkt.app.controller;

import com.rkt.app.dto.requestDto.asset.AssetDto;
import com.rkt.app.dto.requestDto.asset.AssignUserDto;
import com.rkt.app.service.AssetService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/asset")
public class AssetController {

    @Autowired
    private AssetService assetService;

    @PostMapping("/add-asset")
    public ResponseEntity<?> addNewAsset(@Valid @RequestBody() AssetDto assetDto){
        assetService.addNewAsset(assetDto);
        return ResponseEntity.ok("Asset added");
    }

    @PutMapping("/update-asset")
    public ResponseEntity<?> updateAsset(@Valid @RequestBody() AssetDto assetDto){
        assetService.updateAsset(assetDto);
        return ResponseEntity.ok("Asset updated");
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllAsset(@RequestParam(required = false,name = "category",defaultValue = "") String category,
                                         @RequestParam(required = false, name="status",defaultValue = "") String status){
        return ResponseEntity.ok(assetService.getAllAsset(category , status));
    }

    @GetMapping("/get-user-asset")
    public ResponseEntity<?> getUserAsset(@RequestParam(name = "empId") Long empId){
        return ResponseEntity.ok(assetService.getUserAsset(empId));
    }


    @PutMapping("/assign-user")
    public ResponseEntity<?> assignUserToAsset(@RequestBody() AssignUserDto assignUserDto){
        assetService.assignUserToAsset(assignUserDto);
        return ResponseEntity.ok("User assigned successfully");
    }

    @PutMapping("/unassign-user")
    public ResponseEntity<?> unassignUserToAsset(@RequestBody() AssignUserDto assignUserDto){
        assetService.unassignUserToAsset(assignUserDto);
        return ResponseEntity.ok("User unassigned successfully");
    }

    @GetMapping("/get-all-category")
    public ResponseEntity<?> getAllAssetCategory(){
        return ResponseEntity.ok(assetService.getAllAssetCategory());
    }

    @GetMapping("/get-stats")
    public ResponseEntity<?> getStats(@RequestParam(name = "type") String type){
        return ResponseEntity.ok(assetService.getStats(type));
    }

    @PostMapping("/upload-asset-excel")
    public ResponseEntity<String> uploadAssetExcel(@RequestParam("file") MultipartFile excelFile) {
        assetService.processAssetExcel(excelFile);
        return ResponseEntity.ok("Excel file uploaded and processed successfully.");
    }

    @GetMapping("/get-history")
    public ResponseEntity<?> getAssetHistory(@RequestParam(name = "id") long id){
        return ResponseEntity.ok(assetService.getAssetHistory(id));
    }

    @GetMapping("/download-asset-excel")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> downloadAsset(@RequestParam("category") String category,@RequestParam("status") String status ) {
        ByteArrayInputStream data = assetService.downloadAsset(category,status);

        InputStreamResource file = new InputStreamResource(data);
        String fileName = String.format("%s-%s-%s.xlsx",category, status, LocalDate.now());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=" + fileName)
                .contentType(MediaType.parseMediaType("application/vnd.ms-excel"))
                .body(file);
    }

    @GetMapping("/get-user-asset-history")
    public ResponseEntity<?> getUserAssetHistory(@RequestParam(name = "id") long id){
        return ResponseEntity.ok(assetService.getUserAssetHistory(id));
    }

    @PutMapping("/assign-asset-by-ticket")
    public ResponseEntity<?> assignAssetByTicket(@RequestParam(name = "ticketId") long ticketId,
                                                 @RequestParam(name = "assetId") long assetId) {
        System.out.println(ticketId );
        System.out.println(assetId);
        assetService.assignAssetByTicket(ticketId,assetId);
        return ResponseEntity.ok("Ticket Approved and Selected Asset allocated successfully");
    }

    @GetMapping("/send-asset-info-mail-to-users")
    public ResponseEntity<?> sendAssetInfoMailToUser(@RequestParam(name = "userIdArray") List<Long> userIdArray){
        assetService.sendAssetInfoMailToUsers(userIdArray);
        return ResponseEntity.ok("Asset Information Sent to All Employees");
    }

    @GetMapping("/get-user-details-for-asset")
    public ResponseEntity<?> getAssetDetailsForAsset(){
        return ResponseEntity.ok(assetService.getUserDetailsForAsset());
    }
}
