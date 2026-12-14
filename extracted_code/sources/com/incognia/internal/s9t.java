package com.incognia.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class s9t {
    public final List DOu;

    /* renamed from: E, reason: collision with root package name */
    public final Long f38057E;
    public final Long IB;

    /* renamed from: J, reason: collision with root package name */
    public final String f38058J;
    public final String PqK;
    public final Long Qs;

    /* renamed from: R, reason: collision with root package name */
    public final Long f38059R;

    /* renamed from: V, reason: collision with root package name */
    public final Long f38060V;

    /* renamed from: W, reason: collision with root package name */
    public final Long f38061W;

    /* renamed from: b, reason: collision with root package name */
    public final Long f38062b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f38063f9;
    public final String gmP;
    public final Long olU;
    public final String sVU;

    public s9t(Long l10, Long l11, String str, String str2, String str3, String str4, String str5, Long l12, Long l13, Long l14, List list, Long l15, Long l16, Long l17) {
        this.f38062b = l10;
        this.f38061W = l11;
        this.f38063f9 = str;
        this.sVU = str2;
        this.gmP = str3;
        this.f38058J = str4;
        this.PqK = str5;
        this.f38060V = l12;
        this.olU = l13;
        this.f38059R = l14;
        this.DOu = list;
        this.IB = l15;
        this.Qs = l16;
        this.f38057E = l17;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s9t)) {
            return false;
        }
        s9t s9tVar = (s9t) obj;
        return Intrinsics.areEqual(this.f38062b, s9tVar.f38062b) && Intrinsics.areEqual(this.f38061W, s9tVar.f38061W) && Intrinsics.areEqual(this.f38063f9, s9tVar.f38063f9) && Intrinsics.areEqual(this.sVU, s9tVar.sVU) && Intrinsics.areEqual(this.gmP, s9tVar.gmP) && Intrinsics.areEqual(this.f38058J, s9tVar.f38058J) && Intrinsics.areEqual(this.PqK, s9tVar.PqK) && Intrinsics.areEqual(this.f38060V, s9tVar.f38060V) && Intrinsics.areEqual(this.olU, s9tVar.olU) && Intrinsics.areEqual(this.f38059R, s9tVar.f38059R) && Intrinsics.areEqual(this.DOu, s9tVar.DOu) && Intrinsics.areEqual(this.IB, s9tVar.IB) && Intrinsics.areEqual(this.Qs, s9tVar.Qs) && Intrinsics.areEqual(this.f38057E, s9tVar.f38057E);
    }

    public final int hashCode() {
        Long l10 = this.f38062b;
        int hashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.f38061W;
        int hashCode2 = (hashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        String str = this.f38063f9;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sVU;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gmP;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f38058J;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.PqK;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l12 = this.f38060V;
        int hashCode8 = (hashCode7 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.olU;
        int hashCode9 = (hashCode8 + (l13 == null ? 0 : l13.hashCode())) * 31;
        Long l14 = this.f38059R;
        int hashCode10 = (hashCode9 + (l14 == null ? 0 : l14.hashCode())) * 31;
        List list = this.DOu;
        int hashCode11 = (hashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        Long l15 = this.IB;
        int hashCode12 = (hashCode11 + (l15 == null ? 0 : l15.hashCode())) * 31;
        Long l16 = this.Qs;
        int hashCode13 = (hashCode12 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.f38057E;
        return hashCode13 + (l17 != null ? l17.hashCode() : 0);
    }
}
