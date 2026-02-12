package com.rkt.app.serviceImpl.onboardingFormsServiceImpl;

import com.rkt.app.convertor.onboardingFormsConverter.JoiningFormMapper;
import com.rkt.app.dto.onboardingForms.JoiningFormDto;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.entity.onboardingFormsEntity.JoiningFormEntity;
import com.rkt.app.enums.OnboardingFormKey;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.repository.UserRepository;
import com.rkt.app.repository.onboardingFormsRepository.JoiningFormRepository;
import com.rkt.app.service.UserService;
import com.rkt.app.service.onboardingFormsService.JoinFormService;
import com.rkt.app.service.onboardingFormsService.UserOnboardingStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JoinFormServiceImpl implements JoinFormService {

    private final JoiningFormRepository joiningFormRepository;

    private final UserService userService;

    private final UserOnboardingStatusService userOnboardingStatusService;

    @Override
    @Transactional
    public JoiningFormDto saveJoiningForm(JoiningFormDto joiningFormDto) {

//        Long userId = joiningFormDto.getUserId();
//        if (userId == null) {
//            throw new GeneralException("userId is required");
//        }
//
//        // Defensive check (single method)
//        if (joiningFormRepository.existsByUserEntity_Id(userId)) {
//            throw new GeneralException("Joining form already exists for userId: " + userId);
//        }
//
//        UserEntity user = userRepository.findById(userId)
//                .orElseThrow(() -> new GeneralException("User Not found with the ID : " + userId));
        UserEntity user = userService.getUserByToken();

        if(joiningFormRepository.existsByUserEntity(user))
        {
            throw new GeneralException("Joining form already submitted for this user");
        }

        JoiningFormEntity joiningFormEntity = JoiningFormMapper.toEntity(joiningFormDto, user);

        JoiningFormEntity savedUser = joiningFormRepository.save(joiningFormEntity);

        userOnboardingStatusService.markCompleted(user.getId(), OnboardingFormKey.JOINING);

        return JoiningFormMapper.toDto(savedUser);

    }


    @Override
    public List<JoiningFormDto> getAllJoiningForms() {
        return joiningFormRepository.findAll().stream().map(JoiningFormMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public JoiningFormDto getJoiningFormById(Long id) {
        UserEntity user  = userService.getUserByToken();
        if(joiningFormRepository.existsByUserEntity(user))
        {
            throw new GeneralException("Joining form already exists for this user");
        }
        JoiningFormEntity joiningFormEntity = joiningFormRepository.findById(id).orElseThrow(()-> new GeneralException("Joining form not found"));

        if(!(joiningFormEntity.getUserEntity().getId().equals(user.getId())))
        {
            throw new GeneralException("Joining form already exists for this user");
        }
        return JoiningFormMapper.toDto(joiningFormEntity);
    }

    @Transactional
    @Override
    public JoiningFormDto updateJoiningFormById(Long id, JoiningFormDto dto) {

        UserEntity user = userService.getUserByToken();

        JoiningFormEntity existing = joiningFormRepository.findById(id)
                .orElseThrow(() -> new GeneralException("Joining Form not Found"));

        if (dto.getFirstName() != null) existing.setFirstName(dto.getFirstName());
        if (dto.getMiddleName() != null) existing.setMiddleName(dto.getMiddleName());
        if (dto.getLastName() != null) existing.setLastName(dto.getLastName());
        if (dto.getDisplayName() != null) existing.setDisplayName(dto.getDisplayName());
        if (dto.getFatherHusbandName() != null) existing.setFatherHusbandName(dto.getFatherHusbandName());
        if (dto.getDateOfBirth() != null) existing.setDateOfBirth(dto.getDateOfBirth());
        if (dto.getDateOfJoining() != null) existing.setDateOfJoining(dto.getDateOfJoining());
        if (dto.getDesignation() != null) existing.setDesignation(dto.getDesignation());
        if (dto.getPermanentAddress() != null) existing.setPermanentAddress(dto.getPermanentAddress());
        if (dto.getPermanentCity() != null) existing.setPermanentCity(dto.getPermanentCity());
        if (dto.getPermanentState() != null) existing.setPermanentState(dto.getPermanentState());
        if (dto.getPermanentPinCode() != null) existing.setPermanentPinCode(dto.getPermanentPinCode());
        if (dto.getPermanentMobileNo() != null) existing.setPermanentMobileNo(dto.getPermanentMobileNo());
        if (dto.getCorrespondenceAddress() != null) existing.setCorrespondenceAddress(dto.getCorrespondenceAddress());
        if (dto.getCorrespondenceCity() != null) existing.setCorrespondenceCity(dto.getCorrespondenceCity());
        if (dto.getCorrespondenceState() != null) existing.setCorrespondenceState(dto.getCorrespondenceState());
        if (dto.getCorrespondencePinCode() != null) existing.setCorrespondencePinCode(dto.getCorrespondencePinCode());
        if (dto.getCorrespondenceMobileNo() != null) existing.setCorrespondenceMobileNo(dto.getCorrespondenceMobileNo());
        if (dto.getPersonalMobileNo() != null) existing.setPersonalMobileNo(dto.getPersonalMobileNo());
        if (dto.getPersonalEmail() != null) existing.setPersonalEmail(dto.getPersonalEmail());
        if (dto.getPanNumber() != null) existing.setPanNumber(dto.getPanNumber());
        if (dto.getAadharNumber() != null) existing.setAadharNumber(dto.getAadharNumber());
        existing.setMaritalStatus(dto.isMaritalStatus());
        if (dto.getAnniversaryDate() != null) existing.setAnniversaryDate(dto.getAnniversaryDate());
        if (dto.getSpouseName() != null) existing.setSpouseName(dto.getSpouseName());
        if (dto.getSpouseDateofBirth() != null) existing.setSpouseDateofBirth(dto.getSpouseDateofBirth());
        if (dto.getChildName1() != null) existing.setChildName1(dto.getChildName1());
        if (dto.getChildDateOfBirth1() != null) existing.setChildDateOfBirth1(dto.getChildDateOfBirth1());
        if (dto.getRelation1() != null) existing.setRelation1(dto.getRelation1());
        if (dto.getChildName2() != null) existing.setChildName2(dto.getChildName2());
        if (dto.getChildDateOfBirth2() != null) existing.setChildDateOfBirth2(dto.getChildDateOfBirth2());
        if (dto.getRelation2() != null) existing.setRelation2(dto.getRelation2());
        if (dto.getChildName3() != null) existing.setChildName3(dto.getChildName3());
        if (dto.getChildDateOfBirth3() != null) existing.setChildDateOfBirth3(dto.getChildDateOfBirth3());
        if (dto.getRelation3() != null) existing.setRelation3(dto.getRelation3());
        if (dto.getCourse1() != null) existing.setCourse1(dto.getCourse1());
        if (dto.getInstitution1() != null) existing.setInstitution1(dto.getInstitution1());
        if (dto.getBoardOrUniversity1() != null) existing.setBoardOrUniversity1(dto.getBoardOrUniversity1());
        if (dto.getYearOfPassing1() != null) existing.setYearOfPassing1(dto.getYearOfPassing1());
        if (dto.getPercentage1() != null) existing.setPercentage1(dto.getPercentage1());
        if (dto.getCourse2() != null) existing.setCourse2(dto.getCourse2());
        if (dto.getInstitution2() != null) existing.setInstitution2(dto.getInstitution2());
        if (dto.getBoardOrUniversity2() != null) existing.setBoardOrUniversity2(dto.getBoardOrUniversity2());
        if (dto.getYearOfPassing2() != null) existing.setYearOfPassing2(dto.getYearOfPassing2());
        if (dto.getPercentage2() != null) existing.setPercentage2(dto.getPercentage2());
        if (dto.getCourse3() != null) existing.setCourse3(dto.getCourse3());
        if (dto.getInstitution3() != null) existing.setInstitution3(dto.getInstitution3());
        if (dto.getBoardOrUniversity3() != null) existing.setBoardOrUniversity3(dto.getBoardOrUniversity3());
        if (dto.getYearOfPassing3() != null) existing.setYearOfPassing3(dto.getYearOfPassing3());
        if (dto.getPercentage3() != null) existing.setPercentage3(dto.getPercentage3());
        if (dto.getCourse4() != null) existing.setCourse4(dto.getCourse4());
        if (dto.getInstitution4() != null) existing.setInstitution4(dto.getInstitution4());
        if (dto.getBoardOrUniversity4() != null) existing.setBoardOrUniversity4(dto.getBoardOrUniversity4());
        if (dto.getYearOfPassing4() != null) existing.setYearOfPassing4(dto.getYearOfPassing4());
        if (dto.getPercentage4() != null) existing.setPercentage4(dto.getPercentage4());
        if (dto.getCourse5() != null) existing.setCourse5(dto.getCourse5());
        if (dto.getInstitution5() != null) existing.setInstitution5(dto.getInstitution5());
        if (dto.getBoardOrUniversity5() != null) existing.setBoardOrUniversity5(dto.getBoardOrUniversity5());
        if (dto.getYearOfPassing5() != null) existing.setYearOfPassing5(dto.getYearOfPassing5());
        if (dto.getPercentage5() != null) existing.setPercentage5(dto.getPercentage5());
        existing.setFresher(dto.isFresher());
        existing.setExperienced(dto.isExperienced());
        if (dto.getOrganizationName1() != null) existing.setOrganizationName1(dto.getOrganizationName1());
        if (dto.getOrganizationAddress1() != null) existing.setOrganizationAddress1(dto.getOrganizationAddress1());
        if (dto.getOrganizationPinCode1() != null) existing.setOrganizationPinCode1(dto.getOrganizationPinCode1());
        if (dto.getHrMobileNo1() != null) existing.setHrMobileNo1(dto.getHrMobileNo1());
        if (dto.getDoj1() != null) existing.setDoj1(dto.getDoj1());
        if (dto.getDol1() != null) existing.setDol1(dto.getDol1());
        if (dto.getUanNumber1() != null) existing.setUanNumber1(dto.getUanNumber1());
        if (dto.getPfNumber1() != null) existing.setPfNumber1(dto.getPfNumber1());
        if (dto.getOrganizationName2() != null) existing.setOrganizationName2(dto.getOrganizationName2());
        if (dto.getOrganizationAddress2() != null) existing.setOrganizationAddress2(dto.getOrganizationAddress2());
        if (dto.getOrganizationPinCode2() != null) existing.setOrganizationPinCode2(dto.getOrganizationPinCode2());
        if (dto.getHrMobileNo2() != null) existing.setHrMobileNo2(dto.getHrMobileNo2());
        if (dto.getDoj2() != null) existing.setDoj2(dto.getDoj2());
        if (dto.getDol2() != null) existing.setDol2(dto.getDol2());
        if (dto.getUanNumber2() != null) existing.setUanNumber2(dto.getUanNumber2());
        if (dto.getPfNumber2() != null) existing.setPfNumber2(dto.getPfNumber2());
        if (dto.getNationality() != null) existing.setNationality(dto.getNationality());
        if (dto.getReligion() != null) existing.setReligion(dto.getReligion());
        if (dto.getEmergencyContactNumber() != null) existing.setEmergencyContactNumber(dto.getEmergencyContactNumber());
        if (dto.getEmergencyContactName() != null) existing.setEmergencyContactName(dto.getEmergencyContactName());
        if (dto.getBloodGroup() != null) existing.setBloodGroup(dto.getBloodGroup());
        if (dto.getBankName() != null) existing.setBankName(dto.getBankName());
        if (dto.getBranch() != null) existing.setBranch(dto.getBranch());
        if (dto.getIfscCode() != null) existing.setIfscCode(dto.getIfscCode());
        if (dto.getAccountNumber() != null) existing.setAccountNumber(dto.getAccountNumber());
        if (dto.getBeneficiaryName() != null) existing.setBeneficiaryName(dto.getBeneficiaryName());
        if (dto.getRelatedDetails() != null) existing.setRelatedDetails(dto.getRelatedDetails());
        if (dto.getDate() != null) existing.setDate(dto.getDate());
        if (dto.getHrSignature() != null) existing.setHrSignature(dto.getHrSignature());
        if (dto.getCandidateSignature() != null) existing.setCandidateSignature(dto.getCandidateSignature());

        JoiningFormEntity updated = joiningFormRepository.save(existing);
        userOnboardingStatusService.markCompleted(
                existing.getUserEntity().getId(),
                OnboardingFormKey.JOINING
        );
        return JoiningFormMapper.toDto(updated);
    }

    @Override
    @Transactional
    public void deleteJoiningFormById(Long id) {

        UserEntity user = userService.getUserByToken();

        JoiningFormEntity joiningFormEntity = joiningFormRepository.findById(id).orElseThrow(()->
                new GeneralException("Joining Form details not found"));

        if(!joiningFormEntity.getUserEntity().getId().equals(user.getId()))
        {
            throw new GeneralException("Access denied");
        }

        joiningFormEntity.setUserEntity(null);
        joiningFormRepository.deleteById(id);

        System.out.println("Joining form deleted successfully....");
    }
}
