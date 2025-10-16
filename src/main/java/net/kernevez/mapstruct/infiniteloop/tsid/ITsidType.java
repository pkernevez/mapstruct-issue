package net.kernevez.mapstruct.infiniteloop.tsid;

public interface ITsidType {
    record CalendarType() implements ITsidType {
    }

    record Type2() implements ITsidType {
    }
}
