package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class hW4 {

    /* renamed from: W, reason: collision with root package name */
    public final String f37336W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37337b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f37338f9;

    public hW4(String str, String str2, String str3) {
        this.f37337b = str;
        this.f37336W = str2;
        this.f37338f9 = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hW4)) {
            return false;
        }
        hW4 hw4 = (hW4) obj;
        return Intrinsics.areEqual(this.f37337b, hw4.f37337b) && Intrinsics.areEqual(this.f37336W, hw4.f37336W) && Intrinsics.areEqual(this.f37338f9, hw4.f37338f9);
    }

    public final int hashCode() {
        String str = this.f37337b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f37336W;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f37338f9;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
