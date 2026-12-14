package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class N8 {

    /* renamed from: W, reason: collision with root package name */
    public final String f35972W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35973b;

    public N8(String str, String str2) {
        this.f35973b = str;
        this.f35972W = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N8)) {
            return false;
        }
        N8 n82 = (N8) obj;
        return Intrinsics.areEqual(this.f35973b, n82.f35973b) && Intrinsics.areEqual(this.f35972W, n82.f35972W);
    }

    public final int hashCode() {
        String str = this.f35973b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f35972W;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
