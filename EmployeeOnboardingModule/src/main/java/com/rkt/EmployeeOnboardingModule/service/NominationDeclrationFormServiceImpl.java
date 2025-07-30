package com.rkt.EmployeeOnboardingModule.service;

import com.rkt.EmployeeOnboardingModule.dto.NominationDeclarationFormDto;
import com.rkt.EmployeeOnboardingModule.entity.NominationDeclarationFormEntity;
import com.rkt.EmployeeOnboardingModule.entity.UserEntity;
import com.rkt.EmployeeOnboardingModule.exception.ResourceNotFoundException;
import com.rkt.EmployeeOnboardingModule.mapper.NominationDeclarationFormMapper;
import com.rkt.EmployeeOnboardingModule.repository.NominationDeclarationFormRepository;
import com.rkt.EmployeeOnboardingModule.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLOutput;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NominationDeclrationFormServiceImpl implements NominationDeclarationFormService{

    private final UserRepository userRepository;
    private final NominationDeclarationFormRepository nominationDeclarationFormRepository;
    @Override
    public NominationDeclarationFormDto saveForm(NominationDeclarationFormDto nominationDeclarationFormDto) {
        //fetching user by userId
        UserEntity user = userRepository.findById(nominationDeclarationFormDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found with the Id :" + nominationDeclarationFormDto.getUserId()));
        //Mapping dto to Entity
        NominationDeclarationFormEntity nominationDeclarationFormEntity = NominationDeclarationFormMapper.toEntity(nominationDeclarationFormDto,user);
        //setting user to entity
        //Setting the fetched user to the NomintionDeclarationForm
        nominationDeclarationFormEntity.setUserEntity(user);
        //saving the form
        NominationDeclarationFormEntity savedUser = nominationDeclarationFormRepository.save(nominationDeclarationFormEntity);
        //returing the saved user for API calls
        return NominationDeclarationFormMapper.toDto(savedUser);
    }

    @Override
    public NominationDeclarationFormDto getFormById(Long id) {
        NominationDeclarationFormEntity nominationDeclarationFormEntity = nominationDeclarationFormRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Form not found with the ID : "+id));
        return NominationDeclarationFormMapper.toDto(nominationDeclarationFormEntity);
    }

    @Override
    public List<NominationDeclarationFormDto> getAllForms() {
        return nominationDeclarationFormRepository.findAll().stream().map(NominationDeclarationFormMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public NominationDeclarationFormDto updateFormById(Long id, NominationDeclarationFormDto nominationDeclarationFormDto) {
        NominationDeclarationFormEntity existing = nominationDeclarationFormRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nomination Declaration Form Not Found with id: " + id));

        if (nominationDeclarationFormDto.getEmployeeName() != null) existing.setEmployeeName(nominationDeclarationFormDto.getEmployeeName());
        if (nominationDeclarationFormDto.getFatherName() != null) existing.setFatherName(nominationDeclarationFormDto.getFatherName());
        if (nominationDeclarationFormDto.getDesignation() != null) existing.setDesignation(nominationDeclarationFormDto.getDesignation());
        if (nominationDeclarationFormDto.getNomineeName() != null) existing.setNomineeName(nominationDeclarationFormDto.getNomineeName());
        if (nominationDeclarationFormDto.getNomineeRelation() != null) existing.setNomineeRelation(nominationDeclarationFormDto.getNomineeRelation());
        if (nominationDeclarationFormDto.getEmployeeSignature() != null) existing.setEmployeeSignature(nominationDeclarationFormDto.getEmployeeSignature());
        if (nominationDeclarationFormDto.getPresentAddress() != null) existing.setPresentAddress(nominationDeclarationFormDto.getPresentAddress());
        if (nominationDeclarationFormDto.getPermanentAddress() != null) existing.setPermanentAddress(nominationDeclarationFormDto.getPermanentAddress());
        if (nominationDeclarationFormDto.getWitnessName1() != null) existing.setWitnessName1(nominationDeclarationFormDto.getWitnessName1());
        if (nominationDeclarationFormDto.getWitnessName2() != null) existing.setWitnessName2(nominationDeclarationFormDto.getWitnessName2());
        if (nominationDeclarationFormDto.getWitness1Signature() != null) existing.setWitness1Signature(nominationDeclarationFormDto.getWitness1Signature());
        if (nominationDeclarationFormDto.getWitness2Signature() != null) existing.setWitness2Signature(nominationDeclarationFormDto.getWitness2Signature());

        NominationDeclarationFormEntity updated = nominationDeclarationFormRepository.save(existing);
        return NominationDeclarationFormMapper.toDto(updated);
    }


    @Override
    @Transactional
    public void deleteFormById(Long id) {
       NominationDeclarationFormEntity nominationDeclarationFormEntity = nominationDeclarationFormRepository.findById(id)
               .orElseThrow(()->new ResourceNotFoundException("Form Not Found with the ID : "+id));
       UserEntity userEntity = nominationDeclarationFormEntity.getUserEntity();
       if(userEntity!=null)
       {
           userEntity.setNominationDeclarationFormEntity(null);
       }
       nominationDeclarationFormEntity.setUserEntity(null);
       nominationDeclarationFormRepository.deleteById(id);

        System.out.println("Form deleted with the ID : "+id);


    }
}
