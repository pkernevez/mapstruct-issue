package net.kernevez.mapstruct.infiniteloop.common;

import org.mapstruct.MapperConfig;

import static org.mapstruct.CollectionMappingStrategy.TARGET_IMMUTABLE;

@MapperConfig(
        collectionMappingStrategy = TARGET_IMMUTABLE
)
public class MapperCommonConfig {
}
