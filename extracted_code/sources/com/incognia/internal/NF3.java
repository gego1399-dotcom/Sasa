package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class NF3 {

    /* renamed from: W, reason: collision with root package name */
    public final String f35981W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35982b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f35983f9;

    public NF3(String str, String str2, String str3) {
        this.f35982b = str;
        this.f35981W = str2;
        this.f35983f9 = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NF3)) {
            return false;
        }
        NF3 nf3 = (NF3) obj;
        return Intrinsics.areEqual(this.f35982b, nf3.f35982b) && Intrinsics.areEqual(this.f35981W, nf3.f35981W) && Intrinsics.areEqual(this.f35983f9, nf3.f35983f9);
    }

    public final int hashCode() {
        String str = this.f35982b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f35981W;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f35983f9;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
