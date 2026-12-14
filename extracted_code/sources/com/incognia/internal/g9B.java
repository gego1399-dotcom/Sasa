package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class g9B {

    /* renamed from: W, reason: collision with root package name */
    public final int f37255W;

    /* renamed from: b, reason: collision with root package name */
    public final int f37256b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f37257f9;
    public final Integer gmP;
    public final String sVU;

    public g9B(int i10, int i11, String str, String str2, Integer num) {
        this.f37256b = i10;
        this.f37255W = i11;
        this.f37257f9 = str;
        this.sVU = str2;
        this.gmP = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g9B)) {
            return false;
        }
        g9B g9b = (g9B) obj;
        return this.f37256b == g9b.f37256b && this.f37255W == g9b.f37255W && Intrinsics.areEqual(this.f37257f9, g9b.f37257f9) && Intrinsics.areEqual(this.sVU, g9b.sVU) && Intrinsics.areEqual(this.gmP, g9b.gmP);
    }

    public final int hashCode() {
        int b7 = ZnG.b(this.f37255W, Integer.hashCode(this.f37256b) * 31, 31);
        String str = this.f37257f9;
        int hashCode = (b7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sVU;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.gmP;
        return hashCode2 + (num != null ? num.hashCode() : 0);
    }
}
