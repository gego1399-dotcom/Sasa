package com.incognia.internal;

import androidx.room.H;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zhK {

    /* renamed from: J, reason: collision with root package name */
    public final String f38762J;
    public final String PqK;

    /* renamed from: W, reason: collision with root package name */
    public final int f38763W;

    /* renamed from: b, reason: collision with root package name */
    public final c89 f38764b;

    /* renamed from: f9, reason: collision with root package name */
    public final int f38765f9;
    public final long gmP;
    public final int sVU;

    public zhK(c89 c89Var, int i10, int i11, int i12, long j10, String str, String str2) {
        this.f38764b = c89Var;
        this.f38763W = i10;
        this.f38765f9 = i11;
        this.sVU = i12;
        this.gmP = j10;
        this.f38762J = str;
        this.PqK = str2;
    }

    public final boolean b() {
        int i10;
        int i11;
        String str = this.f38762J;
        Integer o12 = str != null ? kotlin.text.p.o1(str) : null;
        String str2 = this.PqK;
        Integer o13 = str2 != null ? kotlin.text.p.o1(str2) : null;
        int i12 = this.f38763W;
        return (i12 == Integer.MAX_VALUE || i12 == 0 || (i10 = this.f38765f9) == Integer.MAX_VALUE || i10 == 0 || -150 > (i11 = this.sVU) || i11 >= 0 || this.f38762J == null || (o12 != null && !new Qj.g(1, H.MAX_BIND_PARAMETER_CNT, 1).f(o12.intValue())) || this.PqK == null || (o13 != null && !new Qj.g(1, H.MAX_BIND_PARAMETER_CNT, 1).f(o13.intValue()))) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zhK)) {
            return false;
        }
        zhK zhk = (zhK) obj;
        return Intrinsics.areEqual(this.f38764b, zhk.f38764b) && this.f38763W == zhk.f38763W && this.f38765f9 == zhk.f38765f9 && this.sVU == zhk.sVU && this.gmP == zhk.gmP && Intrinsics.areEqual(this.f38762J, zhk.f38762J) && Intrinsics.areEqual(this.PqK, zhk.PqK);
    }

    public final int hashCode() {
        int b7 = lci.b(this.gmP, ZnG.b(this.sVU, ZnG.b(this.f38765f9, ZnG.b(this.f38763W, this.f38764b.hashCode() * 31, 31), 31), 31), 31);
        String str = this.f38762J;
        int hashCode = (b7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.PqK;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
