package kh.edu.istad.restapi.mapper;

import kh.edu.istad.restapi.dto.ProductCreateRequest;
import kh.edu.istad.restapi.dto.ProductResponse;
import kh.edu.istad.restapi.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(source = "category.name", target = "categoryName")
    ProductResponse mapProductToProductResponse(Product product);

    @Mapping(target = "category", ignore = true)
    Product mapProductCreateRequestToProduct(ProductCreateRequest productCreateRequest);

}
