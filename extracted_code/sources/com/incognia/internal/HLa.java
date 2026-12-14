package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class HLa {

    /* renamed from: W, reason: collision with root package name */
    public final String f35623W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35624b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f35625f9;
    public final Integer sVU;

    public HLa(Integer num, String str, String str2, String str3) {
        this.f35624b = str;
        this.f35623W = str2;
        this.f35625f9 = str3;
        this.sVU = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HLa)) {
            return false;
        }
        HLa hLa = (HLa) obj;
        return Intrinsics.areEqual(this.f35624b, hLa.f35624b) && Intrinsics.areEqual(this.f35623W, hLa.f35623W) && Intrinsics.areEqual(this.f35625f9, hLa.f35625f9) && Intrinsics.areEqual(this.sVU, hLa.sVU);
    }

    public final int hashCode() {
        String str = this.f35624b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f35623W;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f35625f9;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.sVU;
        return hashCode3 + (num != null ? num.hashCode() : 0);
    }
}
