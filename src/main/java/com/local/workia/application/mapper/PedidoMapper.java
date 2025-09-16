package com.local.workia.application.mapper;

import com.local.workia.application.dto.PedidoRequestDTO;
import com.local.workia.application.dto.PedidoResponseDTO;
import com.local.workia.domain.model.PedidoModel;
import com.local.workia.infrastructure.persistence.entity.PedidoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.springframework.stereotype.Component;

/**
 * Mapper de pedidos para conversión entre DTOs, modelos y entidades.
 * <p>
 * Utiliza MapStruct para generar implementaciones automáticas,
 * garantizando la separación entre capas de entrada, negocio y persistencia.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
@Component
public interface PedidoMapper {

    PedidoModel requestDtoToModel(PedidoRequestDTO dto);

    PedidoResponseDTO modelToResponseDto(PedidoModel model);

    PedidoEntity modelToEntity(PedidoModel model);

    PedidoModel entityToModel(PedidoEntity entity);

}
