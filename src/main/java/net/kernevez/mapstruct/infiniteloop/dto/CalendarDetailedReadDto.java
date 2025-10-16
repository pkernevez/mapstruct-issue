package net.kernevez.mapstruct.infiniteloop.dto;

import net.kernevez.mapstruct.infiniteloop.tsid.ShiftRawId;

public class CalendarDetailedReadDto {
    private ShiftRawId id;

    private String name;

    public ShiftRawId getId() {
        return id;
    }

    public CalendarDetailedReadDto setId(ShiftRawId id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public CalendarDetailedReadDto setName(String name) {
        this.name = name;
        return this;
    }
}
