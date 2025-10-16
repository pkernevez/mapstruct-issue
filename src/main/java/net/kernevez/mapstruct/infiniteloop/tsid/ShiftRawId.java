package net.kernevez.mapstruct.infiniteloop.tsid;

import io.hypersistence.tsid.TSID;

import java.io.Serializable;
import java.util.Objects;

public final class ShiftRawId implements Serializable, Comparable<ShiftRawId> {
    private final TSID tsid;

    public ShiftRawId(long tsid) {
        this.tsid = TSID.from(tsid);
    }

    private ShiftRawId(TSID tsid) {
        this.tsid = tsid;
    }

    public static ShiftRawId from(String tsid) {
        return tsid == null ? null : new ShiftRawId(TSID.from(tsid).toLong());
    }

    public static ShiftRawId from(Long tsid) {
        return tsid == null ? null : new ShiftRawId(tsid);
    }

    public static ShiftRawId from(ShiftId<?> id) {
        return id == null ? null : new ShiftRawId(id.toTsid());
    }

    public static ShiftRawId fast() {
        return new ShiftRawId(TSID.fast());
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ShiftRawId shiftId)) return false;
        return Objects.equals(tsid, shiftId.tsid);
    }

    @Override
    public final int hashCode() {
        return Objects.hashCode(tsid);
    }

    @Override
    public int compareTo(ShiftRawId o) {
        return tsid.compareTo(o.tsid);
    }

    @Override
    public String toString() {
        return tsid.toString();
    }

    public long toLong() {
        return tsid.toLong();
    }

}
