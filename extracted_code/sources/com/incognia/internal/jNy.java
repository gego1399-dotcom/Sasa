package com.incognia.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class jNy {

    /* renamed from: J, reason: collision with root package name */
    public final List f37471J;

    /* renamed from: W, reason: collision with root package name */
    public final long f37472W;

    /* renamed from: b, reason: collision with root package name */
    public final long f37473b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f37474f9;
    public final Long gmP;
    public final Long sVU;

    public jNy(long j10, long j11, String str, Long l10, Long l11, List list) {
        this.f37473b = j10;
        this.f37472W = j11;
        this.f37474f9 = str;
        this.sVU = l10;
        this.gmP = l11;
        this.f37471J = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jNy)) {
            return false;
        }
        jNy jny = (jNy) obj;
        return this.f37473b == jny.f37473b && this.f37472W == jny.f37472W && Intrinsics.areEqual(this.f37474f9, jny.f37474f9) && Intrinsics.areEqual(this.sVU, jny.sVU) && Intrinsics.areEqual(this.gmP, jny.gmP) && Intrinsics.areEqual(this.f37471J, jny.f37471J);
    }

    public final int hashCode() {
        int b7 = lci.b(this.f37472W, Long.hashCode(this.f37473b) * 31, 31);
        String str = this.f37474f9;
        int hashCode = (b7 + (str == null ? 0 : str.hashCode())) * 31;
        Long l10 = this.sVU;
        int hashCode2 = (hashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.gmP;
        int hashCode3 = (hashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        List list = this.f37471J;
        return hashCode3 + (list != null ? list.hashCode() : 0);
    }
}
