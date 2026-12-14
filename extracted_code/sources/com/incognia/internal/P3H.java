package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class P3H {
    public final String DOu;

    /* renamed from: J, reason: collision with root package name */
    public final String f36171J;
    public final String PqK;

    /* renamed from: R, reason: collision with root package name */
    public final long f36172R;

    /* renamed from: V, reason: collision with root package name */
    public final int f36173V;

    /* renamed from: W, reason: collision with root package name */
    public final Boolean f36174W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36175b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f36176f9;
    public final String gmP;
    public final String olU;
    public final String sVU;

    public P3H(String str, Boolean bool, String str2, String str3, String str4, String str5, String str6, int i10, String str7, long j10, String str8) {
        this.f36175b = str;
        this.f36174W = bool;
        this.f36176f9 = str2;
        this.sVU = str3;
        this.gmP = str4;
        this.f36171J = str5;
        this.PqK = str6;
        this.f36173V = i10;
        this.olU = str7;
        this.f36172R = j10;
        this.DOu = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P3H)) {
            return false;
        }
        P3H p3h = (P3H) obj;
        return Intrinsics.areEqual(this.f36175b, p3h.f36175b) && Intrinsics.areEqual(this.f36174W, p3h.f36174W) && Intrinsics.areEqual(this.f36176f9, p3h.f36176f9) && Intrinsics.areEqual(this.sVU, p3h.sVU) && Intrinsics.areEqual(this.gmP, p3h.gmP) && Intrinsics.areEqual(this.f36171J, p3h.f36171J) && Intrinsics.areEqual(this.PqK, p3h.PqK) && this.f36173V == p3h.f36173V && Intrinsics.areEqual(this.olU, p3h.olU) && this.f36172R == p3h.f36172R && Intrinsics.areEqual(this.DOu, p3h.DOu);
    }

    public final int hashCode() {
        String str = this.f36175b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.f36174W;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.f36176f9;
        int b7 = VpS.b(this.sVU, (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.gmP;
        int hashCode3 = (b7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f36171J;
        return Long.hashCode(1776277729192L) + VpS.b(this.DOu, lci.b(this.f36172R, ZnG.b(70901, VpS.b(this.olU, ZnG.b(this.f36173V, VpS.b(this.PqK, (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31);
    }
}
