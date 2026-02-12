package com.rkt.app.convertor;

import com.rkt.app.entity.OtpEntity;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.repository.OtpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.text.DecimalFormat;
import java.util.Random;

@Component
public class OtpUtility {

    @Autowired
    private OtpRepository otpRepository;

    public String OtpGenerator(UserEntity userEntity){
        String otp = new DecimalFormat("000000").format(new Random().nextInt(1000000));

        OtpEntity otpEntity = otpRepository.findByUserEntity(userEntity).orElse(new OtpEntity());

        otpEntity.setGeneratedAt(System.currentTimeMillis());
        otpEntity.setUserEntity(userEntity);
        otpEntity.setOtp(otp);

        otpRepository.save(otpEntity);
        return otp;
    }
}
