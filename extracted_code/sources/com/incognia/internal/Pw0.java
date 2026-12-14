package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Pw0 {

    /* renamed from: W, reason: collision with root package name */
    public final String f36246W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36247b;

    public Pw0(String str, String str2, int i10) {
        str = (i10 & 1) != 0 ? null : str;
        str2 = (i10 & 2) != 0 ? null : str2;
        this.f36247b = str;
        this.f36246W = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pw0)) {
            return false;
        }
        Pw0 pw0 = (Pw0) obj;
        return Intrinsics.areEqual(this.f36247b, pw0.f36247b) && Intrinsics.areEqual(this.f36246W, pw0.f36246W);
    }

    public final int hashCode() {
        String str = this.f36247b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f36246W;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
