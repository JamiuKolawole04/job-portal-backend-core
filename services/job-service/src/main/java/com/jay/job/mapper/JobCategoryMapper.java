package com.jay.job.mapper;

import com.jay.job.dto.response.JobCategoryResponse;
import com.jay.job.model.JobCategory;

import java.util.List;
import java.util.stream.Collectors;

public class JobCategoryMapper {

    private JobCategoryMapper() {
    }

    public static JobCategoryResponse toJobCategoryResponse(JobCategory category, boolean includeChildren) {
        List<JobCategoryResponse> subCategories = null;

        if (includeChildren && category.getSubCategories() != null || !category.getSubCategories().isEmpty()) {
            subCategories = category.getSubCategories()
                    .stream()
                    .map(sub -> toJobCategoryResponse(sub, false))
                    .collect(Collectors.toList());
        }


        JobCategoryResponse response = new JobCategoryResponse();
        response.setId(category.getId());
        response.setName(category.getName());
        response.setSlug(category.getSlug());
        response.setDescription(category.getDescription());
        response.setIconUrl(category.getIconUrl());
        response.setActive(category.getActive());
        response.setParentId(category.getParent() != null ? category.getParent().getId() : null);
        response.setParentName(category.getParent() != null ? category.getParent().getName() : null);
        response.setSubCategories(subCategories);
        response.setCreatedAt(category.getCreatedAt());

        return response;
    }
}
