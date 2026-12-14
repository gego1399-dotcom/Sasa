package com.incognia.internal;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class NnB {
    public final String DOu;
    public final String IB;

    /* renamed from: J, reason: collision with root package name */
    public final String f36045J;
    public final String PqK;
    public final Locale Qs;

    /* renamed from: R, reason: collision with root package name */
    public final String f36046R;

    /* renamed from: V, reason: collision with root package name */
    public final String f36047V;

    /* renamed from: W, reason: collision with root package name */
    public final Double f36048W;

    /* renamed from: b, reason: collision with root package name */
    public final Double f36049b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f36050f9;
    public final String gmP;
    public final String olU;
    public final String sVU;

    public NnB(Double d7, Double d8, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Locale locale) {
        this.f36049b = d7;
        this.f36048W = d8;
        this.f36050f9 = str;
        this.sVU = str2;
        this.gmP = str3;
        this.f36045J = str4;
        this.PqK = str5;
        this.f36047V = str6;
        this.olU = str7;
        this.f36046R = str8;
        this.DOu = str9;
        this.IB = str10;
        this.Qs = locale;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NnB)) {
            return false;
        }
        NnB nnB = (NnB) obj;
        return Intrinsics.areEqual(this.f36049b, nnB.f36049b) && Intrinsics.areEqual(this.f36048W, nnB.f36048W) && Intrinsics.areEqual(this.f36050f9, nnB.f36050f9) && Intrinsics.areEqual(this.sVU, nnB.sVU) && Intrinsics.areEqual(this.gmP, nnB.gmP) && Intrinsics.areEqual(this.f36045J, nnB.f36045J) && Intrinsics.areEqual(this.PqK, nnB.PqK) && Intrinsics.areEqual(this.f36047V, nnB.f36047V) && Intrinsics.areEqual(this.olU, nnB.olU) && Intrinsics.areEqual(this.f36046R, nnB.f36046R) && Intrinsics.areEqual(this.DOu, nnB.DOu) && Intrinsics.areEqual(this.IB, nnB.IB) && Intrinsics.areEqual(this.Qs, nnB.Qs);
    }

    public final int hashCode() {
        Double d7 = this.f36049b;
        int hashCode = (d7 == null ? 0 : d7.hashCode()) * 31;
        Double d8 = this.f36048W;
        int hashCode2 = (hashCode + (d8 == null ? 0 : d8.hashCode())) * 31;
        String str = this.f36050f9;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sVU;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gmP;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f36045J;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.PqK;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f36047V;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.olU;
        int hashCode9 = (hashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f36046R;
        int hashCode10 = (hashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.DOu;
        int hashCode11 = (hashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.IB;
        int hashCode12 = (hashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Locale locale = this.Qs;
        return hashCode12 + (locale != null ? locale.hashCode() : 0);
    }
}
