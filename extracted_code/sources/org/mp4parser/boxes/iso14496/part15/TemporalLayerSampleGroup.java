package org.mp4parser.boxes.iso14496.part15;

import j0.f;
import java.nio.ByteBuffer;
import org.mp4parser.boxes.samplegrouping.GroupEntry;
import zm.a;

/* loaded from: classes4.dex */
public class TemporalLayerSampleGroup extends GroupEntry {
    public static final String TYPE = "tscl";
    int temporalLayerId;
    int tlAvgBitRate;
    int tlAvgFrameRate;
    int tlConstantFrameRate;
    int tlMaxBitRate;
    long tlconstraint_indicator_flags;
    int tllevel_idc;
    long tlprofile_compatibility_flags;
    int tlprofile_idc;
    int tlprofile_space;
    boolean tltier_flag;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TemporalLayerSampleGroup temporalLayerSampleGroup = (TemporalLayerSampleGroup) obj;
        return this.temporalLayerId == temporalLayerSampleGroup.temporalLayerId && this.tlAvgBitRate == temporalLayerSampleGroup.tlAvgBitRate && this.tlAvgFrameRate == temporalLayerSampleGroup.tlAvgFrameRate && this.tlConstantFrameRate == temporalLayerSampleGroup.tlConstantFrameRate && this.tlMaxBitRate == temporalLayerSampleGroup.tlMaxBitRate && this.tlconstraint_indicator_flags == temporalLayerSampleGroup.tlconstraint_indicator_flags && this.tllevel_idc == temporalLayerSampleGroup.tllevel_idc && this.tlprofile_compatibility_flags == temporalLayerSampleGroup.tlprofile_compatibility_flags && this.tlprofile_idc == temporalLayerSampleGroup.tlprofile_idc && this.tlprofile_space == temporalLayerSampleGroup.tlprofile_space && this.tltier_flag == temporalLayerSampleGroup.tltier_flag;
    }

    @Override // org.mp4parser.boxes.samplegrouping.GroupEntry
    public ByteBuffer get() {
        ByteBuffer allocate = ByteBuffer.allocate(20);
        a.J(this.temporalLayerId, allocate);
        allocate.put((byte) (((this.tlprofile_space << 6) + (this.tltier_flag ? 32 : 0) + this.tlprofile_idc) & 255));
        allocate.putInt((int) this.tlprofile_compatibility_flags);
        long j10 = this.tlconstraint_indicator_flags;
        a.G((int) ((281474976710655L & j10) >> 32), allocate);
        allocate.putInt((int) (j10 & 4294967295L));
        allocate.put((byte) (this.tllevel_idc & 255));
        a.G(this.tlMaxBitRate, allocate);
        a.G(this.tlAvgBitRate, allocate);
        allocate.put((byte) (this.tlConstantFrameRate & 255));
        a.G(this.tlAvgFrameRate, allocate);
        return (ByteBuffer) allocate.rewind();
    }

    public int getTemporalLayerId() {
        return this.temporalLayerId;
    }

    public int getTlAvgBitRate() {
        return this.tlAvgBitRate;
    }

    public int getTlAvgFrameRate() {
        return this.tlAvgFrameRate;
    }

    public int getTlConstantFrameRate() {
        return this.tlConstantFrameRate;
    }

    public int getTlMaxBitRate() {
        return this.tlMaxBitRate;
    }

    public long getTlconstraint_indicator_flags() {
        return this.tlconstraint_indicator_flags;
    }

    public int getTllevel_idc() {
        return this.tllevel_idc;
    }

    public long getTlprofile_compatibility_flags() {
        return this.tlprofile_compatibility_flags;
    }

    public int getTlprofile_idc() {
        return this.tlprofile_idc;
    }

    public int getTlprofile_space() {
        return this.tlprofile_space;
    }

    @Override // org.mp4parser.boxes.samplegrouping.GroupEntry
    public String getType() {
        return TYPE;
    }

    public int hashCode() {
        int i10 = ((((((this.temporalLayerId * 31) + this.tlprofile_space) * 31) + (this.tltier_flag ? 1 : 0)) * 31) + this.tlprofile_idc) * 31;
        long j10 = this.tlprofile_compatibility_flags;
        int i11 = (i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.tlconstraint_indicator_flags;
        return ((((((((((i11 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.tllevel_idc) * 31) + this.tlMaxBitRate) * 31) + this.tlAvgBitRate) * 31) + this.tlConstantFrameRate) * 31) + this.tlAvgFrameRate;
    }

    public boolean isTltier_flag() {
        return this.tltier_flag;
    }

    @Override // org.mp4parser.boxes.samplegrouping.GroupEntry
    public void parse(ByteBuffer byteBuffer) {
        this.temporalLayerId = a.z(byteBuffer);
        int a2 = a.a(byteBuffer.get());
        this.tlprofile_space = (a2 & 192) >> 6;
        this.tltier_flag = (a2 & 32) > 0;
        this.tlprofile_idc = a2 & 31;
        this.tlprofile_compatibility_flags = a.x(byteBuffer);
        long u = a.u(byteBuffer) << 32;
        if (u < 0) {
            throw new RuntimeException("I don't know how to deal with UInt64! long is not sufficient and I don't want to use BigInt");
        }
        this.tlconstraint_indicator_flags = a.x(byteBuffer) + u;
        this.tllevel_idc = a.a(byteBuffer.get());
        this.tlMaxBitRate = a.u(byteBuffer);
        this.tlAvgBitRate = a.u(byteBuffer);
        this.tlConstantFrameRate = a.a(byteBuffer.get());
        this.tlAvgFrameRate = a.u(byteBuffer);
    }

    public void setTemporalLayerId(int i10) {
        this.temporalLayerId = i10;
    }

    public void setTlAvgBitRate(int i10) {
        this.tlAvgBitRate = i10;
    }

    public void setTlAvgFrameRate(int i10) {
        this.tlAvgFrameRate = i10;
    }

    public void setTlConstantFrameRate(int i10) {
        this.tlConstantFrameRate = i10;
    }

    public void setTlMaxBitRate(int i10) {
        this.tlMaxBitRate = i10;
    }

    public void setTlconstraint_indicator_flags(long j10) {
        this.tlconstraint_indicator_flags = j10;
    }

    public void setTllevel_idc(int i10) {
        this.tllevel_idc = i10;
    }

    public void setTlprofile_compatibility_flags(long j10) {
        this.tlprofile_compatibility_flags = j10;
    }

    public void setTlprofile_idc(int i10) {
        this.tlprofile_idc = i10;
    }

    public void setTlprofile_space(int i10) {
        this.tlprofile_space = i10;
    }

    public void setTltier_flag(boolean z5) {
        this.tltier_flag = z5;
    }

    @Override // org.mp4parser.boxes.samplegrouping.GroupEntry
    public int size() {
        return 20;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TemporalLayerSampleGroup{temporalLayerId=");
        sb2.append(this.temporalLayerId);
        sb2.append(", tlprofile_space=");
        sb2.append(this.tlprofile_space);
        sb2.append(", tltier_flag=");
        sb2.append(this.tltier_flag);
        sb2.append(", tlprofile_idc=");
        sb2.append(this.tlprofile_idc);
        sb2.append(", tlprofile_compatibility_flags=");
        sb2.append(this.tlprofile_compatibility_flags);
        sb2.append(", tlconstraint_indicator_flags=");
        sb2.append(this.tlconstraint_indicator_flags);
        sb2.append(", tllevel_idc=");
        sb2.append(this.tllevel_idc);
        sb2.append(", tlMaxBitRate=");
        sb2.append(this.tlMaxBitRate);
        sb2.append(", tlAvgBitRate=");
        sb2.append(this.tlAvgBitRate);
        sb2.append(", tlConstantFrameRate=");
        sb2.append(this.tlConstantFrameRate);
        sb2.append(", tlAvgFrameRate=");
        return f.j(sb2, this.tlAvgFrameRate, '}');
    }
}
