package net.kernevez.mapstruct.infiniteloop.common;

import net.kernevez.mapstruct.infiniteloop.tsid.ITsidType;
import net.kernevez.mapstruct.infiniteloop.tsid.ShiftId;
import net.kernevez.mapstruct.infiniteloop.tsid.ShiftRawId;
import org.mapstruct.Mapper;

@Mapper(config = MapperCommonConfig.class)
public abstract class CommonMapper {

    //    public <T extends ITsidType> ShiftId<T> toShiftId(ShiftRawId id) {
//            return ShiftId.from(id);
//}
    public ShiftId toShiftId(ShiftRawId id) {
        return ShiftId.from(id);
    }
}
