package com.ecommerce.project.dto.category.response;

import com.ecommerce.project.dto.category.request.CategoryDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryResponse {
    List<CategoryDTO> content;
    private Integer pageNumber;
    private Integer pageSize;
    private Long totalElement;
    private  Integer totalPages;
    private boolean lastPage;
}
