package com.rkt.app.serviceImpl;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.rkt.app.convertor.TaskExcelConvertor;
import com.rkt.app.dto.requestDto.asset.AssetDto;
import com.rkt.app.dto.requestDto.asset.AssignUserDto;
import com.rkt.app.dto.responseDto.asset.AssetResponseDto;
import com.rkt.app.entity.*;
import com.rkt.app.exception.*;
import com.rkt.app.mail.AssetUtil;
import com.rkt.app.mail.MailService;
import com.rkt.app.repository.*;
import com.rkt.app.security.CustomUserDetails;
import com.rkt.app.service.AssetService;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static java.lang.String.format;

@Service
public class AssetServiceImpl implements AssetService {

    @Autowired
    private AssetRepository assetRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AssetHistoryRepository assetHistoryRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private AssetUtil assetUtil;

    @Autowired
    private MailTemplateRepository mailTemplateRepository;

    @Autowired
    private MailService mailService;

    public void checkRole(UserEntity userEntity){
        Set<RolesEntity> setOfRoles = userEntity.getSetOfRoles();

        boolean isPresent = setOfRoles.stream()
                .anyMatch(
                        rolesEntity -> rolesEntity.getRole().equals("ASSET-MANAGER")
                );

        if (!isPresent){
            throw new GeneralException("You don't have access to perform this action");
        }
    }

    @Override
    public void addNewAsset(AssetDto assetDto) {
        String code = assetDto.getCode();
        String serial = assetDto.getSerial();

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails= (CustomUserDetails) authentication.getPrincipal();
        long id =  customUserDetails.getUserId();
        UserEntity userEntity = userRepository.findById(id).orElseThrow(()-> new UserNotPresentException("User is not exists"));
        checkRole(userEntity);
//        Set<RolesEntity> setOfRoles = userEntity.getSetOfRoles();
//        if (!setOfRoles.contains("ASSET-MANAGER")){
//            throw new GeneralException("You don't have access to perform this action");
//        }

        CategoryEntity categoryEntity = categoryRepository.findById(assetDto.getCategoryId())
                .orElseThrow(() -> new GeneralException("Category not found"));

        if (assetRepository.existsByCode(code)) {
            throw new AssetAlreadyExistException("This asset is already present...");
        }
        if (assetRepository.existsBySerial(serial)) {
            throw new AssetAlreadyExistException("This asset is already present...");
        }

        AssetEntity assetEntity = AssetEntity
                .builder()
                .code(assetDto.getCode())
                .location(assetDto.getLocation())
                .country(assetDto.getCountry())
                .manufacturer(assetDto.getManufacturer())
                .model(assetDto.getModel())
                .serial(assetDto.getSerial())
                .categoryEntity(categoryEntity)
                .status("AVAILABLE")
                .vendorName(assetDto.getVendorName())
                .purchaseDate(assetDto.getPurchaseDate())
                .warrantyExpiredDate(assetDto.getWarrantyExpiredDate())
                .warrantyAmcStatus(assetDto.getWarrantyAmcStatus())
//                .cost(assetDto.getCost())
                .cpu(assetDto.getCpu())
                .hdd(assetDto.getHdd())
                .memory(assetDto.getMemory())
                .operatingSystem(assetDto.getOperatingSystem())
                .accessories(assetDto.getAccessories())
                .remarks(assetDto.getRemarks())
                .build();

        assetRepository.save(assetEntity);

    }

    @Override
    public void updateAsset(AssetDto assetDto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        long id = customUserDetails.getUserId();
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new UserNotPresentException("User does not exist"));

        checkRole(userEntity);

        long assetId = assetDto.getId();

        AssetEntity assetEntity = assetRepository.findById(assetId)
                .orElseThrow(() -> new AssetNotPresentException("Asset doesn't exist"));

        CategoryEntity categoryEntity = categoryRepository.findById(assetDto.getCategoryId())
                .orElseThrow(() -> new GeneralException("Category not found"));

        // Current status & new status comparison with user assignment check
        String currentStatus = assetEntity.getStatus();
        String newStatus = assetDto.getStatus();

        UserEntity assignedUser = assetEntity.getUserEntity();

        if ("ASSIGNED".equalsIgnoreCase(currentStatus)
                && assignedUser != null
                && !currentStatus.equalsIgnoreCase(newStatus)) {
            throw new GeneralException("Unassign the user from the asset before changing the status");
        }

        assetEntity.setModel(assetDto.getModel());
        assetEntity.setCategoryEntity(categoryEntity);
        assetEntity.setCode(assetDto.getCode());
        assetEntity.setSerial(assetDto.getSerial());
        assetEntity.setManufacturer(assetDto.getManufacturer());
        assetEntity.setStatus(newStatus);
        assetEntity.setLocation(assetDto.getLocation());
        assetEntity.setCountry(assetDto.getCountry());
        assetEntity.setVendorName(assetDto.getVendorName());
        assetEntity.setPurchaseDate(assetDto.getPurchaseDate());
        assetEntity.setWarrantyExpiredDate(assetDto.getWarrantyExpiredDate());
        assetEntity.setWarrantyAmcStatus(assetDto.getWarrantyAmcStatus());
        assetEntity.setCpu(assetDto.getCpu());
        assetEntity.setHdd(assetDto.getHdd());
        assetEntity.setMemory(assetDto.getMemory());
        assetEntity.setOperatingSystem(assetDto.getOperatingSystem());
        assetEntity.setAccessories(assetDto.getAccessories());
        assetEntity.setRemarks(assetDto.getRemarks());

        assetRepository.save(assetEntity);
    }


//    @Override
//    public void updateAsset(AssetDto assetDto) {
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        CustomUserDetails customUserDetails= (CustomUserDetails) authentication.getPrincipal();
//        long id =  customUserDetails.getUserId();
//        UserEntity userEntity = userRepository.findById(id).orElseThrow(()-> new UserNotPresentException("User is not exists"));
//
//        checkRole(userEntity);
//        long assetId = assetDto.getId();
//
//        AssetEntity assetEntity = assetRepository.findById(assetId)
//                .orElseThrow(() -> new AssetNotPresentException("Asset doesn't exists"));
//
//        CategoryEntity categoryEntity = categoryRepository.findById(assetDto.getCategoryId())
//                .orElseThrow(() -> new GeneralException("Category not found"));
//
//        assetEntity.setModel(assetDto.getModel());
//        assetEntity.setCategoryEntity(categoryEntity);
//        assetEntity.setCode(assetDto.getCode());
//        assetEntity.setSerial(assetDto.getSerial());
//        assetEntity.setManufacturer(assetDto.getManufacturer());
//        assetEntity.setStatus(assetDto.getStatus());
//        assetEntity.setLocation(assetDto.getLocation());
//        assetEntity.setCountry(assetDto.getCountry());
//        assetEntity.setVendorName(assetDto.getVendorName());
//        assetEntity.setPurchaseDate(assetDto.getPurchaseDate());
//        assetEntity.setWarrantyExpiredDate(assetDto.getWarrantyExpiredDate());
//        assetEntity.setWarrantyAmcStatus(assetDto.getWarrantyAmcStatus());
////        assetEntity.setCost(assetDto.getCost());
//        assetEntity.setCpu(assetDto.getCpu());
//        assetEntity.setHdd(assetDto.getHdd());
//        assetEntity.setMemory(assetDto.getMemory());
//        assetEntity.setOperatingSystem(assetDto.getOperatingSystem());
//        assetEntity.setAccessories(assetDto.getAccessories());
//        assetEntity.setRemarks(assetDto.getRemarks());
//
//        assetRepository.save(assetEntity);
//    }

    @Override
    public List<?> getAllAssetCategory() {
        List<String> allDistinctCategory = assetRepository.findAllDistinctCategory();
        return allDistinctCategory;
    }

    @Override
    public Map<String, Map<String, Long>> getStats(String type) {
        List<Object[]> allStats = assetRepository.getAssetStats(type);

        Map<String, Map<String, Long>> stat = new HashMap<>();


        for (Object[] obj : allStats) {
            String category = (String) obj[0];
            String status = (String) obj[1];
            long count = (long) obj[2];
            if (stat.containsKey(category)) {

                stat.get(category).put(status, count);
            } else {

                Map<String, Long> map = new HashMap<>();
                if (status == null) {
                    map.put(category, count);
                } else {
                    map.put(status, count);
                }
                stat.put(category, map);
            }
        }

        return stat;
    }

    @Override
    public List<AssetResponseDto> getAllAsset(String category, String status) {

        List<AssetResponseDto> assetDtoList = new ArrayList<>();

        if (category.equals("") || status.equals("")) {

            List<AssetEntity> listOfAllAssetByCategory = assetRepository.findAll();

            for (AssetEntity assetEntity : listOfAllAssetByCategory) {

                var userEntity = assetEntity.getUserEntity();

                var employeeEntity = userEntity == null ? null : employeeRepository.findByUserEntity_Id(userEntity.getId());

                var department = employeeEntity == null ? null : employeeEntity.getDepartmentEntity().getDepartmentName();

                AssetResponseDto assetResponseDto = AssetResponseDto
                        .builder()
                        .id(assetEntity.getId())
                        .code(assetEntity.getCode())
                        .location(assetEntity.getLocation())
                        .country(assetEntity.getCountry())
                        .manufacturer(assetEntity.getManufacturer())
                        .model(assetEntity.getModel())
                        .serial(assetEntity.getSerial())
                        .status(assetEntity.getStatus())
                        .category(assetEntity.getCategoryEntity().getCategory())
                        .categoryId(assetEntity.getCategoryEntity().getId())
                        .employee(employeeEntity)
                        .issuedAt(assetEntity.getIssuedAt())
                        .department(department)
                        .vendorName(assetEntity.getVendorName())
                        .purchaseDate(assetEntity.getPurchaseDate())
                        .warrantyExpiredDate(assetEntity.getWarrantyExpiredDate())
                        .warrantyAmcStatus(assetEntity.getWarrantyAmcStatus())
//                        .cost(assetEntity.getCost())
                        .cpu(assetEntity.getCpu())
                        .hdd(assetEntity.getHdd())
                        .memory(assetEntity.getMemory())
                        .operatingSystem(assetEntity.getOperatingSystem())
                        .accessories(assetEntity.getAccessories())
                        .remarks(assetEntity.getRemarks())
                        .build();

                assetDtoList.add(assetResponseDto);
            }

        } else {
//            List<AssetEntity> listOfAllAsset = assetRepository.findByCategoryEntity_CategoryLikeIgnoreCase(category);
            List<AssetEntity> listOfAllAsset = assetRepository.findByCategoryEntity_CategoryLikeIgnoreCaseAndStatusIgnoreCase(category, status);

            for (AssetEntity assetEntity : listOfAllAsset) {
                var userEntity = assetEntity.getUserEntity();

                var employeeEntity = userEntity == null ? null : employeeRepository.findByUserEntity_Id(userEntity.getId());

                var department = employeeEntity == null ? null : employeeEntity.getDepartmentEntity().getDepartmentName();

                AssetResponseDto assetResponseDto = AssetResponseDto
                        .builder()
                        .id(assetEntity.getId())
                        .code(assetEntity.getCode())
                        .location(assetEntity.getLocation())
                        .country(assetEntity.getCountry())
                        .manufacturer(assetEntity.getManufacturer())
                        .model(assetEntity.getModel())
                        .serial(assetEntity.getSerial())
                        .status(assetEntity.getStatus())
                        .category(assetEntity.getCategoryEntity().getCategory())
                        .categoryId(assetEntity.getCategoryEntity().getId())
                        .employee(employeeEntity)
                        .issuedAt(assetEntity.getIssuedAt())
                        .department(department)
                        .vendorName(assetEntity.getVendorName())
                        .purchaseDate(assetEntity.getPurchaseDate())
                        .warrantyExpiredDate(assetEntity.getWarrantyExpiredDate())
                        .warrantyAmcStatus(assetEntity.getWarrantyAmcStatus())
//                        .cost(assetEntity.getCost())
                        .cpu(assetEntity.getCpu())
                        .hdd(assetEntity.getHdd())
                        .memory(assetEntity.getMemory())
                        .operatingSystem(assetEntity.getOperatingSystem())
                        .accessories(assetEntity.getAccessories())
                        .remarks(assetEntity.getRemarks())
                        .build();

                assetDtoList.add(assetResponseDto);
            }
        }
        return assetDtoList;
    }

    @Override
    public void assignUserToAsset(AssignUserDto assignUserDto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails= (CustomUserDetails) authentication.getPrincipal();
        long id =  customUserDetails.getUserId();
        UserEntity userEntity2 = userRepository.findById(id).orElseThrow(()-> new UserNotPresentException("User is not exists"));

//        Set<RolesEntity> setOfRoles = userEntity2.getSetOfRoles();
//        if (!setOfRoles.contains("ASSET-MANAGER")){
//            throw new GeneralException("You don't have access to perform this action");
//        }
        checkRole(userEntity2);
        long assetId = assignUserDto.getAssetId();


        AssetEntity assetEntity = assetRepository.findById(assetId)
                .orElseThrow(() -> new AssetNotPresentException("Asset with this id is not present..."));

        String status = assetEntity.getStatus();

        if (!status.equals("AVAILABLE")) {
            throw new AssetNotPresentException("You can not assign this asset");
        }

        UserEntity userEntity = userRepository.findById(assignUserDto.getUserId())
                .orElseThrow(() -> new UserNotPresentException("User does not exist"));

        assetEntity.setUserEntity(userEntity);
        assetEntity.setIssuedAt(new Date());
        assetEntity.setStatus("ASSIGNED");

        assetRepository.save(assetEntity);


    }

    @Override
    public void unassignUserToAsset(AssignUserDto assignUserDto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails= (CustomUserDetails) authentication.getPrincipal();
        long id =  customUserDetails.getUserId();
        UserEntity userEntity2 = userRepository.findById(id).orElseThrow(()-> new UserNotPresentException("User is not exists"));

//        Set<RolesEntity> setOfRoles = userEntity2.getSetOfRoles();
//        if (!setOfRoles.contains("ASSET-MANAGER")){
//            throw new GeneralException("You don't have access to perform this action");
//        }
        checkRole(userEntity2);

        long assetId = assignUserDto.getAssetId();
        AssetEntity assetEntity = assetRepository.findById(assetId)
                .orElseThrow(() -> new AssetNotPresentException("Asset with this id is not present..."));

        UserEntity userEntity = assetEntity.getUserEntity();
        String status = assetEntity.getStatus();

        if (!status.equals("ASSIGNED")) {
            throw new AssetNotPresentException("This asset is not assigned");
        }


        AssetHistoryEntity assetHistoryEntity = AssetHistoryEntity
                .builder()
                .assetEntity(assetEntity)
                .empId(employeeRepository.findByUserEntity_Id(userEntity.getId()).getEmpId())
                .name(userEntity.getName())
                .assignedDate(assetEntity.getIssuedAt())
                .returnDate(new Date())
                .build();

        assetHistoryRepository.save(assetHistoryEntity);

        assetEntity.setUserEntity(null);
        assetEntity.setStatus("AVAILABLE");
        assetEntity.setIssuedAt(null);

        assetRepository.save(assetEntity);
    }

    @Override
    public void processAssetExcel(MultipartFile excelFile) {
        try (InputStream inputStream = excelFile.getInputStream()) {
            XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
            XSSFSheet sheet = workbook.getSheetAt(0);

            List<AssetEntity> assetEntityList = new ArrayList<>();

            Iterator<Row> rowIterator = sheet.iterator();

            int count = 0;

            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();

                if (count == 0) {
                    count++;
                    continue;
                }

                String code = row.getCell(14).getStringCellValue();
                String serial = row.getCell(13).getStringCellValue();

                CategoryEntity categoryEntity = categoryRepository.findByCategoryIgnoreCase(row.getCell(15).getStringCellValue())
                        .orElseThrow(() -> new GeneralException("Category not found"));

                if (assetRepository.existsByCode(code)) {
                    throw new AssetAlreadyExistException("This asset is already present...");
                }
                if (assetRepository.existsBySerial(serial)) {
                    throw new AssetAlreadyExistException("This asset is already present...");
                }

                EmployeeEntity employeeEntity = employeeRepository.findByEmpId((long) row.getCell(2).getNumericCellValue())
                        .orElse(null);

                UserEntity userEntity = employeeEntity == null ? null : employeeEntity.getUserEntity();

                AssetEntity assetEntity = AssetEntity
                        .builder()
                        .code(code)
                        .location(row.getCell(3).getStringCellValue())
                        .country(row.getCell(4).getStringCellValue())
                        .manufacturer(row.getCell(11).getStringCellValue())
                        .model(row.getCell(12).getStringCellValue())
                        .serial(serial)
                        .categoryEntity(categoryEntity)
                        .status(row.getCell(9).getStringCellValue())
                        .vendorName(row.getCell(16).getStringCellValue())
                        .purchaseDate(row.getCell(17).getDateCellValue())
                        .warrantyExpiredDate(row.getCell(18).getDateCellValue())
                        .warrantyAmcStatus(row.getCell(19).getStringCellValue())
//                        .cost(assetDto.getCost())
                        .cpu(row.getCell(20).getStringCellValue())
//                        .hdd(assetDto.getHdd())
//                        .memory(assetDto.getMemory())
                        .operatingSystem(row.getCell(21).getStringCellValue())
//                        .accessories(assetDto.getAccessories())
                        .remarks(row.getCell(22).getStringCellValue())
                        .userEntity(userEntity)
                        .issuedAt(row.getCell(6).getDateCellValue())
                        .build();

                assetEntityList.add(assetEntity);
            }
            assetRepository.saveAll(assetEntityList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Object getAssetHistory(long id) {
        List<AssetHistoryEntity> assetHistory = assetHistoryRepository.findByAssetEntity_Id(id);
        return assetHistory;
    }

    @Override
    public List<?> getUserAsset(Long empId) {

        List<AssetResponseDto> assetDtoList = new ArrayList<>();

        List<AssetEntity> listOfAllAsset = assetRepository.findByUserEntity_EmployeeEntity_EmpId(empId);

        for (AssetEntity assetEntity : listOfAllAsset) {
            var userEntity = assetEntity.getUserEntity();

//            var employeeEntity = userEntity==null ? null : employeeRepository.findByUserEntity_Id(userEntity.getId());

//            var department = employeeEntity==null ? null : employeeEntity.getDepartmentEntity().getDepartmentName();

            AssetResponseDto assetResponseDto = AssetResponseDto
                    .builder()
                    .id(assetEntity.getId())
                    .code(assetEntity.getCode())
                    .location(assetEntity.getLocation())
                    .country(assetEntity.getCountry())
                    .manufacturer(assetEntity.getManufacturer())
                    .model(assetEntity.getModel())
                    .serial(assetEntity.getSerial())
                    .status(assetEntity.getStatus())
                    .category(assetEntity.getCategoryEntity().getCategory())
                    .categoryId(assetEntity.getCategoryEntity().getId())
//                    .employee(employeeEntity)
                    .issuedAt(assetEntity.getIssuedAt())
//                    .department(department)
                    .vendorName(assetEntity.getVendorName())
                    .purchaseDate(assetEntity.getPurchaseDate())
                    .warrantyExpiredDate(assetEntity.getWarrantyExpiredDate())
                    .warrantyAmcStatus(assetEntity.getWarrantyAmcStatus())
//                        .cost(assetEntity.getCost())
                    .cpu(assetEntity.getCpu())
                    .hdd(assetEntity.getHdd())
                    .memory(assetEntity.getMemory())
                    .operatingSystem(assetEntity.getOperatingSystem())
                    .accessories(assetEntity.getAccessories())
                    .remarks(assetEntity.getRemarks())
                    .build();

            assetDtoList.add(assetResponseDto);
        }
        return assetDtoList;
    }

    @Override
    public ByteArrayInputStream downloadAsset(String category, String status) {
        List<Object[]> allAsset = new ArrayList<>();
        allAsset = assetRepository.getAllAssetByCategoryWithStatus(category, status);

        if (status.equalsIgnoreCase("All")) {
            allAsset = assetRepository.getAllAssetByCategory(category);
        }
        if (allAsset.isEmpty()) {
            throw new GeneralException("NOTHING TO DOWNLOAD");
        }
        // *** CONVERT THE DATA TO EXCEL SHEET *****
        // and store it in a byteArrayInputStream....
        return TaskExcelConvertor.AssetDataToExcel(allAsset);
    }

    @Override
    public Map<String, List<?>> getUserAssetHistory(long id) {
        List<Object[]> userPastAsset = assetHistoryRepository.getUserPastAssetList(id);

        var userPastAssetList = userPastAsset.stream()
                .map(
                        (pastAssetObj) ->
                                Map.of(
                                        "category", pastAssetObj[0] != null ? pastAssetObj[0]:"NA",
                                        "code", pastAssetObj[1]!= null ? pastAssetObj[1]:"NA",
                                        "serial", pastAssetObj[2]!= null ? pastAssetObj[2]:"NA",
                                        "model", pastAssetObj[3]!= null ? pastAssetObj[3]:"NA",
                                        "assignedDate", pastAssetObj[4]!= null ? pastAssetObj[4]:"NA",
                                        "returnedDate", pastAssetObj[5]!= null ? pastAssetObj[5]:"NA"
//                                        "location",pastAssetObj[5]
                                )
                )
                .toList();

        List<Object[]> userCurrentAsset = assetRepository.getUserCurrentAssetList(id);

        var userCurrentAssetList = userCurrentAsset.stream()
                .map(
                        (currentAssetObj) ->
                                Map.of(
                                        "category", currentAssetObj[0] != null ? currentAssetObj[0]:"NA",
                                        "code", currentAssetObj[1]!= null ? currentAssetObj[1]:"NA",
                                        "serial", currentAssetObj[2]!= null ? currentAssetObj[2]:"NA",
                                        "model", currentAssetObj[3]!= null ? currentAssetObj[3]:"NA",
                                        "assignedDate", currentAssetObj[4]!= null ? currentAssetObj[4]:"NA"
                                )
                )
                .toList();
//        List<AssetEntity> userPastAssetList = assetHistoryRepositoryByEmpId.stream()
//                .map(AssetHistoryEntity::getAssetEntity)
//                .toList();

        Map<String, List<?>> userAssetMap = new HashMap<>();
        userAssetMap.put("userCurrentAssetList", userCurrentAssetList);
        userAssetMap.put("userPastAssetList", userPastAssetList);

        return userAssetMap;
    }

    @Override
    public void assignAssetByTicket(long ticketId, long assetId) {
        String rawBody = """
    <p><span style="font-family: Impact, Charcoal, sans-serif; font-size: 30px; color: rgb(74, 134, 232);">Asset Requirement Application</span></p>
    <p><span style="font-family: Impact, Charcoal, sans-serif; font-size: 30px; color: rgb(74, 134, 232);"><br></span></p>
    <table border="1px" cellpadding="3px" style="border-collapse: collapse; width: 460px; height: 168px;">
        <tbody>
            <tr>
                <td><strong>Ticket Id</strong></td>
                <td>%s</td>
            </tr>
            <tr>
                <td style="width: 0.20vw;"><strong>Employee Code</strong></td>
                <td style="width: 0.79vw;">%s</td>
            </tr>
            <tr>
                <td><strong>Employee Name</strong></td>
                <td>%s</td>
            </tr>
            <tr>
                <td><strong>Application Date</strong></td>
                <td>%s</td>
            </tr>
            <tr>
                <td><strong>Action Taken on</strong></td>
                <td>%s</td>
            </tr>
            <tr>
                <td><strong>Demand for Asset</strong></td>
                <td>%s</td>
            </tr>
            <tr>
                <td><strong>Status</strong></td>
                <td>%s</td>
            </tr>
            <tr>
                <td><strong>Remark</strong></td>
                <td>%s</td>
            </tr>
        </tbody>
    </table>
    <p><br></p>
    <p><strong>Asset Details:</strong></p>
    <table border="1px" cellpadding="3px" style="border-collapse: collapse; width: 460px; height: 168px;">
        <tbody>
            <tr>
                <td><strong>Code</strong></td>
                <td>%s</td>
            </tr>
            <tr>
                <td><strong>Serial</strong></td>
                <td>%s</td>
            </tr>
            <tr>
                <td><strong>Model</strong></td>
                <td>%s</td>
            </tr>
            <tr>
                <td><strong>CPU</strong></td>
                <td>%s</td>
            </tr>
            <tr>
                <td><strong>HDD</strong></td>
                <td>%s</td>
            </tr>
        </tbody>
    </table>
    <p><br></p>
    <p>If you have any questions or need further assistance, please feel free to contact us.</p>
    <p>This is an automated email. Please do not reply directly to this message.</p>
""";
        // Fetch the ticket by ID
        TicketEntity ticketEntity = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new GeneralException("Ticket not found"));

        // Fetch the user entity
        UserEntity userEntity = ticketEntity.getUserEntity();
        if (ticketEntity.getCode() != 300) {
            throw new GeneralException("You cannot perform this action on the ticket");
        }

        // Fetch the asset entity
        AssetEntity assetEntity = assetRepository.findById(assetId)
                .orElseThrow(() -> new GeneralException("Asset not found"));

        // Check if the asset is available
        String status = assetEntity.getStatus();
        if (!status.equals("AVAILABLE")) {
            throw new AssetNotPresentException("You cannot assign this asset");
        }

        // Assign the asset to the user
        assetEntity.setUserEntity(userEntity);
        assetEntity.setIssuedAt(new Date());
        assetEntity.setStatus("ASSIGNED");
        assetRepository.save(assetEntity);

        // Update the ticket status
        ticketEntity.setCode(400); // 400 status for allocated
        ticketEntity.setStatus("Allocated");
        ticketEntity.setState(0);
        ticketRepository.save(ticketEntity);

        // Fetch the manager entity
        UserEntity manager = userRepository.findById(userEntity.getManager())
                .orElseThrow(() -> new UserNotPresentException("Manager not found"));

        // Fetch the mail template
        MailTemplateEntity mailTemplateEntity = mailTemplateRepository.findByCode(1)
                .orElseThrow(() -> new GeneralException("Mail Template not found"));

        String from = mailTemplateEntity.getFromEmail();
        String subject = mailTemplateEntity.getSubject();

        // Format the email body with ticket and asset details
        String text = format(rawBody,
                "RKT-AST-" + ticketEntity.getId(),
                userEntity.getEmployeeEntity().getEmpId(),
                userEntity.getName(),
                ticketEntity.getTicketRaisedOn().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
                LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
                ticketEntity.getCategory(),
                """
                <span style="color: green;"><b>Allocated</b></span>
                """,
                ticketEntity.getRemark(),
//                assetEntity.getId(),
                getValueOrDefault(assetEntity.getCode()),
                getValueOrDefault(assetEntity.getSerial()),
                getValueOrDefault(assetEntity.getModel()),
                getValueOrDefault(assetEntity.getCpu()),
                getValueOrDefault(assetEntity.getHdd())
        );

        // Send the email to the user
        String userTo = userEntity.getEmail();
        mailService.sendmail(from, subject, text, userTo);

        // Send the email to the manager
        String managerTo = manager.getEmail();
        mailService.sendmail(from, subject, text, managerTo);
    }

    // Helper method to handle null values
    private String getValueOrDefault(Object value) {
        return (value != null && !value.toString().trim().isEmpty()) ? value.toString() : "N/A";
    }

    @Override
    public void sendAssetInfoMailToUsers(List<Long> userIdArray) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails= (CustomUserDetails) authentication.getPrincipal();
        long id =  customUserDetails.getUserId();
        UserEntity userEntity = userRepository.findById(id).orElseThrow(()-> new UserNotPresentException("User is not exists"));
        checkRole(userEntity);
        assetUtil.sendAssetInfoMailToUsers(userIdArray);
    }

    @Override
    public List<Map<String, Object>> getUserDetailsForAsset() {
        return assetRepository.getUserDetailsForAsset();
    }
}
