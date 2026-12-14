package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class j1D {
    public final String DOu;

    /* renamed from: J, reason: collision with root package name */
    public final String f37438J;
    public final String PqK;

    /* renamed from: R, reason: collision with root package name */
    public final long f37439R;

    /* renamed from: V, reason: collision with root package name */
    public final String f37440V;

    /* renamed from: W, reason: collision with root package name */
    public final String f37441W;

    /* renamed from: b, reason: collision with root package name */
    public final long f37442b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f37443f9;
    public final String gmP;
    public final String olU;
    public final String sVU;

    public j1D(long j10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j11, String str9) {
        this.f37442b = j10;
        this.f37441W = str;
        this.f37443f9 = str2;
        this.sVU = str3;
        this.gmP = str4;
        this.f37438J = str5;
        this.PqK = str6;
        this.f37440V = str7;
        this.olU = str8;
        this.f37439R = j11;
        this.DOu = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1D)) {
            return false;
        }
        j1D j1d = (j1D) obj;
        return this.f37442b == j1d.f37442b && Intrinsics.areEqual(this.f37441W, j1d.f37441W) && Intrinsics.areEqual(this.f37443f9, j1d.f37443f9) && Intrinsics.areEqual(this.sVU, j1d.sVU) && Intrinsics.areEqual(this.gmP, j1d.gmP) && Intrinsics.areEqual(this.f37438J, j1d.f37438J) && Intrinsics.areEqual(this.PqK, j1d.PqK) && Intrinsics.areEqual(this.f37440V, j1d.f37440V) && Intrinsics.areEqual(this.olU, j1d.olU) && this.f37439R == j1d.f37439R && Intrinsics.areEqual(this.DOu, j1d.DOu);
    }

    public final int hashCode() {
        int hashCode = Long.hashCode(this.f37442b) * 31;
        String str = this.f37441W;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f37443f9;
        int b7 = VpS.b(this.sVU, (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.gmP;
        int hashCode3 = (b7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f37438J;
        return Long.hashCode(1776277729192L) + VpS.b(this.DOu, lci.b(this.f37439R, ZnG.b(70901, VpS.b(this.olU, VpS.b(this.f37440V, VpS.b(this.PqK, (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31);
    }
}
