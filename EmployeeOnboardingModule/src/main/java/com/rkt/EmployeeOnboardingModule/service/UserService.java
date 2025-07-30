package com.rkt.EmployeeOnboardingModule.service;

import com.rkt.EmployeeOnboardingModule.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Transactional
    public void deleteUserById(Long id)
    {
        userRepository.deleteById(id);
    }

}
