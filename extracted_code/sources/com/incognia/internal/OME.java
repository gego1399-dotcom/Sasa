package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OME {

    /* renamed from: W, reason: collision with root package name */
    public final String f36090W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36091b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f36092f9;
    public final String sVU;

    public OME(String str, String str2, String str3, String str4) {
        this.f36091b = str;
        this.f36090W = str2;
        this.f36092f9 = str3;
        this.sVU = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OME)) {
            return false;
        }
        OME ome = (OME) obj;
        return Intrinsics.areEqual(this.f36091b, ome.f36091b) && Intrinsics.areEqual(this.f36090W, ome.f36090W) && Intrinsics.areEqual(this.f36092f9, ome.f36092f9) && Intrinsics.areEqual(this.sVU, ome.sVU);
    }

    public final int hashCode() {
        String str = this.f36091b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f36090W;
        return this.sVU.hashCode() + VpS.b(this.f36092f9, (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }
}
