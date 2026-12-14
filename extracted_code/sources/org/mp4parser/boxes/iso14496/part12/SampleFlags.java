package org.mp4parser.boxes.iso14496.part12;

import j0.f;
import java.nio.ByteBuffer;
import zm.a;

/* loaded from: classes4.dex */
public class SampleFlags {
    private byte isLeading;
    private byte reserved;
    private int sampleDegradationPriority;
    private byte sampleDependsOn;
    private byte sampleHasRedundancy;
    private byte sampleIsDependedOn;
    private boolean sampleIsDifferenceSample;
    private byte samplePaddingValue;

    public SampleFlags() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SampleFlags sampleFlags = (SampleFlags) obj;
        return this.isLeading == sampleFlags.isLeading && this.reserved == sampleFlags.reserved && this.sampleDegradationPriority == sampleFlags.sampleDegradationPriority && this.sampleDependsOn == sampleFlags.sampleDependsOn && this.sampleHasRedundancy == sampleFlags.sampleHasRedundancy && this.sampleIsDependedOn == sampleFlags.sampleIsDependedOn && this.sampleIsDifferenceSample == sampleFlags.sampleIsDifferenceSample && this.samplePaddingValue == sampleFlags.samplePaddingValue;
    }

    public void getContent(ByteBuffer byteBuffer) {
        byteBuffer.putInt((int) ((this.reserved << 28) | (this.isLeading << 26) | (this.sampleDependsOn << 24) | (this.sampleIsDependedOn << 22) | (this.sampleHasRedundancy << 20) | (this.samplePaddingValue << 17) | ((this.sampleIsDifferenceSample ? 1 : 0) << 16) | this.sampleDegradationPriority));
    }

    public byte getIsLeading() {
        return this.isLeading;
    }

    public int getReserved() {
        return this.reserved;
    }

    public int getSampleDegradationPriority() {
        return this.sampleDegradationPriority;
    }

    public int getSampleDependsOn() {
        return this.sampleDependsOn;
    }

    public int getSampleHasRedundancy() {
        return this.sampleHasRedundancy;
    }

    public int getSampleIsDependedOn() {
        return this.sampleIsDependedOn;
    }

    public int getSamplePaddingValue() {
        return this.samplePaddingValue;
    }

    public int hashCode() {
        return (((((((((((((this.reserved * 31) + this.isLeading) * 31) + this.sampleDependsOn) * 31) + this.sampleIsDependedOn) * 31) + this.sampleHasRedundancy) * 31) + this.samplePaddingValue) * 31) + (this.sampleIsDifferenceSample ? 1 : 0)) * 31) + this.sampleDegradationPriority;
    }

    public boolean isSampleIsDifferenceSample() {
        return this.sampleIsDifferenceSample;
    }

    public void setIsLeading(byte b7) {
        this.isLeading = b7;
    }

    public void setReserved(int i10) {
        this.reserved = (byte) i10;
    }

    public void setSampleDegradationPriority(int i10) {
        this.sampleDegradationPriority = i10;
    }

    public void setSampleDependsOn(int i10) {
        this.sampleDependsOn = (byte) i10;
    }

    public void setSampleHasRedundancy(int i10) {
        this.sampleHasRedundancy = (byte) i10;
    }

    public void setSampleIsDependedOn(int i10) {
        this.sampleIsDependedOn = (byte) i10;
    }

    public void setSampleIsDifferenceSample(boolean z5) {
        this.sampleIsDifferenceSample = z5;
    }

    public void setSamplePaddingValue(int i10) {
        this.samplePaddingValue = (byte) i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SampleFlags{reserved=");
        sb2.append((int) this.reserved);
        sb2.append(", isLeading=");
        sb2.append((int) this.isLeading);
        sb2.append(", depOn=");
        sb2.append((int) this.sampleDependsOn);
        sb2.append(", isDepOn=");
        sb2.append((int) this.sampleIsDependedOn);
        sb2.append(", hasRedundancy=");
        sb2.append((int) this.sampleHasRedundancy);
        sb2.append(", padValue=");
        sb2.append((int) this.samplePaddingValue);
        sb2.append(", isDiffSample=");
        sb2.append(this.sampleIsDifferenceSample);
        sb2.append(", degradPrio=");
        return f.j(sb2, this.sampleDegradationPriority, '}');
    }

    public SampleFlags(ByteBuffer byteBuffer) {
        long x10 = a.x(byteBuffer);
        this.reserved = (byte) (((-268435456) & x10) >> 28);
        this.isLeading = (byte) ((201326592 & x10) >> 26);
        this.sampleDependsOn = (byte) ((50331648 & x10) >> 24);
        this.sampleIsDependedOn = (byte) ((12582912 & x10) >> 22);
        this.sampleHasRedundancy = (byte) ((3145728 & x10) >> 20);
        this.samplePaddingValue = (byte) ((917504 & x10) >> 17);
        this.sampleIsDifferenceSample = ((65536 & x10) >> 16) > 0;
        this.sampleDegradationPriority = (int) (x10 & 65535);
    }
}
