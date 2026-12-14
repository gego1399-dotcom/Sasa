package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class i3p {

    /* renamed from: W, reason: collision with root package name */
    public final String f37394W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37395b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f37396f9;
    public final String sVU;

    public i3p(String str, String str2, String str3, String str4) {
        this.f37395b = str;
        this.f37394W = str2;
        this.f37396f9 = str3;
        this.sVU = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i3p)) {
            return false;
        }
        i3p i3pVar = (i3p) obj;
        return Intrinsics.areEqual(this.f37395b, i3pVar.f37395b) && Intrinsics.areEqual(this.f37394W, i3pVar.f37394W) && Intrinsics.areEqual(this.f37396f9, i3pVar.f37396f9) && Intrinsics.areEqual(this.sVU, i3pVar.sVU);
    }

    public final int hashCode() {
        int b7 = VpS.b(this.f37394W, this.f37395b.hashCode() * 31, 31);
        String str = this.f37396f9;
        int hashCode = (b7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sVU;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
