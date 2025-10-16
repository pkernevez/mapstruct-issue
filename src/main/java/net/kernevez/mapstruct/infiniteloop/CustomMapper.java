package net.kernevez.mapstruct.infiniteloop;

import net.kernevez.mapstruct.infiniteloop.common.MapperCommonConfig;
import net.kernevez.mapstruct.infiniteloop.dto.CalendarDetailedReadDto;
import net.kernevez.mapstruct.infiniteloop.entity.FullCalendar;
import net.kernevez.mapstruct.infiniteloop.tsid.ITsidType;
import net.kernevez.mapstruct.infiniteloop.tsid.ShiftId;
import net.kernevez.mapstruct.infiniteloop.tsid.ShiftRawId;
import org.mapstruct.Mapper;

@Mapper(config = MapperCommonConfig.class )
public interface CustomMapper {
    // This declaration is working fine, but create an uncheck error:
    // [WARNING] PbMapStruct/target/generated-sources/annotations/net/kernevez/mapstruct/infiniteloop/CustomMapperImpl.java:[27,23] unchecked conversion
    //  required: net.kernevez.mapstruct.infiniteloop.tsid.ShiftId<net.kernevez.mapstruct.infiniteloop.tsid.ITsidType.CalendarType>
    default ShiftId  toShiftId(ShiftRawId id) {
    // This declaration create the infinite loop
//    default <T extends ITsidType> ShiftId<T>  toShiftId(ShiftRawId id) {
        return ShiftId.from(id);
    }

    FullCalendar toFullCalendar(CalendarDetailedReadDto dto);
}
