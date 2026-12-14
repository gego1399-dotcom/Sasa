package org.mp4parser.boxes.iso14496.part15;

import j0.f;
import java.nio.ByteBuffer;
import org.mp4parser.boxes.samplegrouping.GroupEntry;
import zm.a;

/* loaded from: classes4.dex */
public class SyncSampleEntry extends GroupEntry {
    public static final String TYPE = "sync";
    int nalUnitType;
    int reserved;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SyncSampleEntry syncSampleEntry = (SyncSampleEntry) obj;
        return this.nalUnitType == syncSampleEntry.nalUnitType && this.reserved == syncSampleEntry.reserved;
    }

    @Override // org.mp4parser.boxes.samplegrouping.GroupEntry
    public ByteBuffer get() {
        ByteBuffer allocate = ByteBuffer.allocate(1);
        a.J(this.nalUnitType + (this.reserved << 6), allocate);
        return (ByteBuffer) allocate.rewind();
    }

    public int getNalUnitType() {
        return this.nalUnitType;
    }

    public int getReserved() {
        return this.reserved;
    }

    @Override // org.mp4parser.boxes.samplegrouping.GroupEntry
    public String getType() {
        return TYPE;
    }

    public int hashCode() {
        return (this.reserved * 31) + this.nalUnitType;
    }

    @Override // org.mp4parser.boxes.samplegrouping.GroupEntry
    public void parse(ByteBuffer byteBuffer) {
        int z5 = a.z(byteBuffer);
        this.reserved = (z5 & 192) >> 6;
        this.nalUnitType = z5 & 63;
    }

    public void setNalUnitType(int i10) {
        this.nalUnitType = i10;
    }

    public void setReserved(int i10) {
        this.reserved = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SyncSampleEntry{reserved=");
        sb2.append(this.reserved);
        sb2.append(", nalUnitType=");
        return f.j(sb2, this.nalUnitType, '}');
    }
}
