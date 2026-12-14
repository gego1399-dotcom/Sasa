package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zPj {

    /* renamed from: W, reason: collision with root package name */
    public final String f38736W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38737b;

    public zPj(String str, String str2) {
        this.f38737b = str;
        this.f38736W = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zPj)) {
            return false;
        }
        zPj zpj = (zPj) obj;
        return Intrinsics.areEqual(this.f38737b, zpj.f38737b) && Intrinsics.areEqual(this.f38736W, zpj.f38736W);
    }

    public final int hashCode() {
        String str = this.f38737b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f38736W;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
