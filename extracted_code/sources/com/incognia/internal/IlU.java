package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IlU {

    /* renamed from: W, reason: collision with root package name */
    public final String f35705W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35706b;

    /* renamed from: f9, reason: collision with root package name */
    public final Integer f35707f9;
    public final Float sVU;

    public IlU(String str, String str2, Integer num, Float f6) {
        this.f35706b = str;
        this.f35705W = str2;
        this.f35707f9 = num;
        this.sVU = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IlU)) {
            return false;
        }
        IlU ilU = (IlU) obj;
        return Intrinsics.areEqual(this.f35706b, ilU.f35706b) && Intrinsics.areEqual(this.f35705W, ilU.f35705W) && Intrinsics.areEqual(this.f35707f9, ilU.f35707f9) && Intrinsics.areEqual(this.sVU, ilU.sVU);
    }

    public final int hashCode() {
        String str = this.f35706b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f35705W;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f35707f9;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Float f6 = this.sVU;
        return hashCode3 + (f6 != null ? f6.hashCode() : 0);
    }
}
