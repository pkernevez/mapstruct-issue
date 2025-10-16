package net.kernevez.mapstruct.infiniteloop.entity;

import net.kernevez.mapstruct.infiniteloop.tsid.ITsidType;
import net.kernevez.mapstruct.infiniteloop.tsid.ShiftId;

public class FullCalendar {
    private final ShiftId<ITsidType.CalendarType> id;
    private final String name;

    public FullCalendar(ShiftId<ITsidType.CalendarType> id, String name) {
        this.id = id;
        this.name = name;
    }

    public ShiftId<ITsidType.CalendarType> getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
