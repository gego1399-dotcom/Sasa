package com.incognia.internal;

/* loaded from: classes4.dex */
public final class fZ {

    /* renamed from: W, reason: collision with root package name */
    public final int f37218W;

    /* renamed from: b, reason: collision with root package name */
    public final int f37219b;

    public fZ(int i10, int i11) {
        this.f37219b = i10;
        this.f37218W = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fZ)) {
            return false;
        }
        fZ fZVar = (fZ) obj;
        return this.f37219b == fZVar.f37219b && this.f37218W == fZVar.f37218W;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f37218W) + (Integer.hashCode(this.f37219b) * 31);
    }
}
