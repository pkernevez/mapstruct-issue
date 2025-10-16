package net.kernevez.mapstruct.infiniteloop.tsid;

import io.hypersistence.tsid.TSID;

import java.io.Serializable;
import java.util.Objects;

public class ShiftId<T extends ITsidType> implements Serializable, Comparable<ShiftId<T>> {
    private final TSID tsid;

    private ShiftId(TSID tsid) {
        this.tsid = tsid;
    }

    public ShiftId(String tsid) {
        this.tsid = TSID.from(tsid);
    }

    public static <T extends ITsidType> ShiftId<T> from(String tsid) {
        return new ShiftId<>(TSID.from(tsid));
    }

    public static <T extends ITsidType> ShiftId<T> from(long tsid) {
        return new ShiftId<>(TSID.from(tsid));
    }

    public static <T extends ITsidType> ShiftId<T> from(ShiftRawId rawId) {
        return rawId == null ? null : new ShiftId<>(TSID.from(rawId.toLong()));
    }

    public static <T extends ITsidType> ShiftId<T> from(TSID tsid) {
        return new ShiftId<>(tsid);
    }

    public static <T extends ITsidType> ShiftId<T> fast() {
        return new ShiftId<>(TSID.fast());
    }


    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ShiftId<?> shiftId)) return false;
        return Objects.equals(tsid, shiftId.tsid);
    }

    @Override
    public final int hashCode() {
        return Objects.hashCode(tsid);
    }

    @Override
    public int compareTo(ShiftId<T> shiftId) {
        return tsid.compareTo(shiftId.tsid);
    }

    @Override
    public String toString() {
        return tsid.toString();
    }

    public long toLong() {
        return tsid.toLong();
    }

    public TSID toTsid() {
        return tsid;
    }

    public ShiftRawId toRawId() {
        return ShiftRawId.from(this);
    }
}
