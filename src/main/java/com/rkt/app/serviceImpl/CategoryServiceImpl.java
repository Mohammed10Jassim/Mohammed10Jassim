package com.rkt.app.serviceImpl;

import com.rkt.app.dto.requestDto.category.CategoryDto;
import com.rkt.app.entity.AssetEntity;
import com.rkt.app.entity.CategoryEntity;
import com.rkt.app.entity.RolesEntity;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.exception.GeneralException;
import com.rkt.app.exception.UserNotPresentException;
import com.rkt.app.repository.CategoryRepository;
import com.rkt.app.repository.UserRepository;
import com.rkt.app.security.CustomUserDetails;
import com.rkt.app.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void addNewCategory(CategoryDto categoryDto) {
        String category = categoryDto.getCategory();
        if (category.isBlank()){
            throw new GeneralException("Category can't be blank");
        }

        if (categoryRepository.existsByCategoryIgnoreCase(category)){
            throw new GeneralException("Category already exists");
        }
        CategoryEntity categoryEntity = CategoryEntity
                .builder()
                .category(categoryDto.getCategory())
                .type(categoryDto.getType())
                .visibleToUser(categoryDto.getVisibleToUser())
                .build();

        categoryRepository.save(categoryEntity);
    }

    @Override
    public List<?> getAllCategory() {
        List<CategoryDto> categoryDtoList = new ArrayList<>();

        List<CategoryEntity> categoryEntities = categoryRepository.findAll();

        for (CategoryEntity categoryEntity:categoryEntities){
            CategoryDto categoryDto = CategoryDto
                    .builder()
                    .id(categoryEntity.getId())
                    .category(categoryEntity.getCategory())
                    .type(categoryEntity.getType())
                    .visibleToUser(categoryEntity.isVisibleToUser())
                    .build();

            categoryDtoList.add(categoryDto);
        }
        return categoryDtoList;
    }

    @Override
    public void updateCategory(CategoryDto categoryDto) {
        long id = categoryDto.getId();

        CategoryEntity categoryEntity = categoryRepository.findById(id)
                .orElseThrow(()->new GeneralException("Category not exists"));

        categoryEntity.setCategory(categoryDto.getCategory().toUpperCase());
        categoryEntity.setType(categoryDto.getType().toUpperCase());
        categoryEntity.setVisibleToUser(categoryDto.getVisibleToUser());

        categoryRepository.save(categoryEntity);
    }

    @Override
    public void deleteCategory(long categoryId) {
            CategoryEntity categoryEntity  = categoryRepository.findById(categoryId)
                    .orElseThrow(()-> new GeneralException("Category not exists")
                    );

        Set<AssetEntity> setOfAsset = categoryEntity.getSetOfAssetEntity();
        if (setOfAsset.isEmpty()){
            categoryRepository.deleteById(categoryId);
            return;
        }

        throw new GeneralException("Category can't be deleted");
    }

    @Override
    public List<CategoryDto> getFilteredCategoriesForUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        long userId = customUserDetails.getUserId();
        UserEntity userEntity = userRepository.findById(userId)
                .orElseThrow(() -> new GeneralException("User not found"));

        Set<RolesEntity> roles = userEntity.getSetOfRoles();

        boolean isAdminOrManager = roles.stream()
                .anyMatch(role -> role.getRole().equals("ASSET-MANAGER") || role.getRole().equals("ADMINISTRATOR"));

        List<CategoryEntity> categoryEntities;

        if (isAdminOrManager) {
            categoryEntities = categoryRepository.findAll();
        } else {
            categoryEntities = categoryRepository.findByVisibleToUserTrue();
        }

        List<CategoryDto> categoryDtoList = new ArrayList<>();
        for (CategoryEntity category : categoryEntities) {
            CategoryDto categoryDto = CategoryDto.builder()
                    .id(category.getId())
                    .category(category.getCategory())
                    .type(category.getType())
                    .visibleToUser(category.isVisibleToUser())
                    .build();
            categoryDtoList.add(categoryDto);
        }
        return categoryDtoList;
    }
}
