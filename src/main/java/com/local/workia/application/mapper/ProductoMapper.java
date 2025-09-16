package com.local.workia.application.mapper;

import com.local.workia.application.dto.ProductoDTO;
import com.local.workia.application.dto.ProductoResponseDTO;
import com.local.workia.domain.model.ProductoModel;
import com.local.workia.infrastructure.persistence.entity.ProductoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.springframework.stereotype.Component;

/**
 * Mapper de productos para conversión entre DTOs, modelos y entidades.
 * <p>
 * Utiliza MapStruct para generar automáticamente las implementaciones
 * de los métodos de mapeo, facilitando la separación entre capas.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
@Component
public interface ProductoMapper {

    ProductoModel productoDtoToModel(ProductoDTO dto);

    ProductoResponseDTO productoModelToResponseDto(ProductoModel model);

    ProductoEntity productoModelToEntity(ProductoModel model);

    ProductoModel productoEntityToModel(ProductoEntity entity);

}
