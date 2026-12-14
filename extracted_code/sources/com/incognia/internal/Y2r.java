package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Y2r {

    /* renamed from: W, reason: collision with root package name */
    public final String f36769W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36770b;

    public Y2r(String str, String str2) {
        this.f36770b = str;
        this.f36769W = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y2r)) {
            return false;
        }
        Y2r y2r = (Y2r) obj;
        return Intrinsics.areEqual(this.f36770b, y2r.f36770b) && Intrinsics.areEqual(this.f36769W, y2r.f36769W);
    }

    public final int hashCode() {
        String str = this.f36770b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f36769W;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
