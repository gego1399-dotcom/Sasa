package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class fKw {

    /* renamed from: W, reason: collision with root package name */
    public final String f37200W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37201b;

    /* renamed from: f9, reason: collision with root package name */
    public final Integer f37202f9;
    public final String sVU;

    public fKw(Integer num, String str, String str2, String str3) {
        this.f37201b = str;
        this.f37200W = str2;
        this.f37202f9 = num;
        this.sVU = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fKw)) {
            return false;
        }
        fKw fkw = (fKw) obj;
        return Intrinsics.areEqual(this.f37201b, fkw.f37201b) && Intrinsics.areEqual(this.f37200W, fkw.f37200W) && Intrinsics.areEqual(this.f37202f9, fkw.f37202f9) && Intrinsics.areEqual(this.sVU, fkw.sVU);
    }

    public final int hashCode() {
        String str = this.f37201b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f37200W;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f37202f9;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.sVU;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }
}
