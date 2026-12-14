package com.incognia.internal;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class v0k {
    public final Boolean DOu;

    /* renamed from: E, reason: collision with root package name */
    public final String f38313E;
    public final Long FL;
    public final Set IB;

    /* renamed from: J, reason: collision with root package name */
    public final Boolean f38314J;

    /* renamed from: L, reason: collision with root package name */
    public final Integer f38315L;

    /* renamed from: P, reason: collision with root package name */
    public final Integer f38316P;
    public final Boolean PqK;
    public final Integer Qs;

    /* renamed from: R, reason: collision with root package name */
    public final Boolean f38317R;

    /* renamed from: V, reason: collision with root package name */
    public final Boolean f38318V;

    /* renamed from: W, reason: collision with root package name */
    public final String f38319W;

    /* renamed from: Y, reason: collision with root package name */
    public final Integer f38320Y;
    public final String ar;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f38321b;

    /* renamed from: f9, reason: collision with root package name */
    public final Boolean f38322f9;
    public final Boolean gmP;

    /* renamed from: n9, reason: collision with root package name */
    public final String f38323n9;
    public final Boolean olU;
    public final Boolean sVU;

    public v0k(Integer num, String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Set set, Integer num2, String str2, String str3, Integer num3, Integer num4, Integer num5, Long l10, String str4) {
        this.f38321b = num;
        this.f38319W = str;
        this.f38322f9 = bool;
        this.sVU = bool2;
        this.gmP = bool3;
        this.f38314J = bool4;
        this.PqK = bool5;
        this.f38318V = bool6;
        this.olU = bool7;
        this.f38317R = bool8;
        this.DOu = bool9;
        this.IB = set;
        this.Qs = num2;
        this.f38313E = str2;
        this.f38323n9 = str3;
        this.f38320Y = num3;
        this.f38316P = num4;
        this.f38315L = num5;
        this.FL = l10;
        this.ar = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0k)) {
            return false;
        }
        v0k v0kVar = (v0k) obj;
        return Intrinsics.areEqual(this.f38321b, v0kVar.f38321b) && Intrinsics.areEqual(this.f38319W, v0kVar.f38319W) && Intrinsics.areEqual(this.f38322f9, v0kVar.f38322f9) && Intrinsics.areEqual(this.sVU, v0kVar.sVU) && Intrinsics.areEqual(this.gmP, v0kVar.gmP) && Intrinsics.areEqual(this.f38314J, v0kVar.f38314J) && Intrinsics.areEqual(this.PqK, v0kVar.PqK) && Intrinsics.areEqual(this.f38318V, v0kVar.f38318V) && Intrinsics.areEqual(this.olU, v0kVar.olU) && Intrinsics.areEqual(this.f38317R, v0kVar.f38317R) && Intrinsics.areEqual(this.DOu, v0kVar.DOu) && Intrinsics.areEqual(this.IB, v0kVar.IB) && Intrinsics.areEqual(this.Qs, v0kVar.Qs) && Intrinsics.areEqual(this.f38313E, v0kVar.f38313E) && Intrinsics.areEqual(this.f38323n9, v0kVar.f38323n9) && Intrinsics.areEqual(this.f38320Y, v0kVar.f38320Y) && Intrinsics.areEqual(this.f38316P, v0kVar.f38316P) && Intrinsics.areEqual(this.f38315L, v0kVar.f38315L) && Intrinsics.areEqual(this.FL, v0kVar.FL) && Intrinsics.areEqual(this.ar, v0kVar.ar);
    }

    public final int hashCode() {
        Integer num = this.f38321b;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f38319W;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f38322f9;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.sVU;
        int hashCode4 = (hashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.gmP;
        int hashCode5 = (hashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.f38314J;
        int hashCode6 = (hashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.PqK;
        int hashCode7 = (hashCode6 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.f38318V;
        int hashCode8 = (hashCode7 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.olU;
        int hashCode9 = (hashCode8 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.f38317R;
        int hashCode10 = (hashCode9 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.DOu;
        int hashCode11 = (hashCode10 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        Set set = this.IB;
        int hashCode12 = (hashCode11 + (set == null ? 0 : set.hashCode())) * 31;
        Integer num2 = this.Qs;
        int hashCode13 = (hashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.f38313E;
        int hashCode14 = (hashCode13 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f38323n9;
        int hashCode15 = (hashCode14 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.f38320Y;
        int hashCode16 = (hashCode15 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f38316P;
        int hashCode17 = (hashCode16 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.f38315L;
        int hashCode18 = (hashCode17 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Long l10 = this.FL;
        int hashCode19 = (hashCode18 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str4 = this.ar;
        return hashCode19 + (str4 != null ? str4.hashCode() : 0);
    }
}
