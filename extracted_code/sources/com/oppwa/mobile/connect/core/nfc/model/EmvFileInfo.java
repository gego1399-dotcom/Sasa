package com.oppwa.mobile.connect.core.nfc.model;

import java.util.Objects;

/* loaded from: classes4.dex */
public class EmvFileInfo {

    /* renamed from: a, reason: collision with root package name */
    private final byte f39445a;

    /* renamed from: b, reason: collision with root package name */
    private final int f39446b;

    /* renamed from: c, reason: collision with root package name */
    private final int f39447c;

    public EmvFileInfo(byte b7, int i10, int i11) {
        this.f39445a = b7;
        this.f39446b = i10;
        this.f39447c = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            EmvFileInfo emvFileInfo = (EmvFileInfo) obj;
            if (this.f39445a == emvFileInfo.f39445a && this.f39446b == emvFileInfo.f39446b && this.f39447c == emvFileInfo.f39447c) {
                return true;
            }
        }
        return false;
    }

    public int getFirstRecord() {
        return this.f39446b;
    }

    public int getLastRecord() {
        return this.f39447c;
    }

    public byte getSfi() {
        return this.f39445a;
    }

    public int hashCode() {
        return Objects.hash(Byte.valueOf(this.f39445a), Integer.valueOf(this.f39446b), Integer.valueOf(this.f39447c));
    }
}
