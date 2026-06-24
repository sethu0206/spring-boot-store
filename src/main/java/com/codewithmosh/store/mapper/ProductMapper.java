package com.codewithmosh.store.mapper;

import com.codewithmosh.store.dto.OrderProductDto;
import com.codewithmosh.store.dto.ProductDto;
import com.codewithmosh.store.dto.RegisterProduct;
import com.codewithmosh.store.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.Optional;

@Mapper(componentModel = "spring")
public interface ProductMapper {
   @Mapping(target ="categoryId",source="category.id" )
    ProductDto toDto(Product product);

    OrderProductDto toOrderDto(Product product);

   Product toProduct(RegisterProduct request);

    @Mapping(target="id",ignore = true)
    void update(ProductDto productDto, @MappingTarget Product product);
}

