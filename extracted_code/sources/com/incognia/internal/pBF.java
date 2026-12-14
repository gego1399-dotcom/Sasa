package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class pBF {

    /* renamed from: W, reason: collision with root package name */
    public final String f37845W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37846b;

    public pBF(String str, String str2) {
        this.f37846b = str;
        this.f37845W = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pBF)) {
            return false;
        }
        pBF pbf = (pBF) obj;
        return Intrinsics.areEqual(this.f37846b, pbf.f37846b) && Intrinsics.areEqual(this.f37845W, pbf.f37845W);
    }

    public final int hashCode() {
        String str = this.f37846b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f37845W;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
