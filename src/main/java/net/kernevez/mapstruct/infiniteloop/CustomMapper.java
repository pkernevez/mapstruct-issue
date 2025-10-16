package net.kernevez.mapstruct.infiniteloop;

import net.kernevez.mapstruct.infiniteloop.common.CommonMapper;
import net.kernevez.mapstruct.infiniteloop.common.MapperCommonConfig;
import net.kernevez.mapstruct.infiniteloop.dto.CalendarDetailedReadDto;
import net.kernevez.mapstruct.infiniteloop.entity.FullCalendar;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(config = MapperCommonConfig.class, uses = {CommonMapper.class})
public interface CustomMapper {
    FullCalendar toFullCalendar(CalendarDetailedReadDto dto);
}
