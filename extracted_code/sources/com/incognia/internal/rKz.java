package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class rKz {
    public final String DOu;

    /* renamed from: J, reason: collision with root package name */
    public final String f38007J;
    public final String PqK;

    /* renamed from: R, reason: collision with root package name */
    public final String f38008R;

    /* renamed from: V, reason: collision with root package name */
    public final String f38009V;

    /* renamed from: W, reason: collision with root package name */
    public final String f38010W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38011b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f38012f9;
    public final String gmP;
    public final String olU;
    public final String sVU;

    public rKz(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f38011b = str;
        this.f38010W = str2;
        this.f38012f9 = str3;
        this.sVU = str4;
        this.gmP = str5;
        this.f38007J = str6;
        this.PqK = str7;
        this.f38009V = str8;
        this.olU = str9;
        this.f38008R = str10;
        this.DOu = str11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rKz)) {
            return false;
        }
        rKz rkz = (rKz) obj;
        return Intrinsics.areEqual(this.f38011b, rkz.f38011b) && Intrinsics.areEqual(this.f38010W, rkz.f38010W) && Intrinsics.areEqual(this.f38012f9, rkz.f38012f9) && Intrinsics.areEqual(this.sVU, rkz.sVU) && Intrinsics.areEqual(this.gmP, rkz.gmP) && Intrinsics.areEqual(this.f38007J, rkz.f38007J) && Intrinsics.areEqual(this.PqK, rkz.PqK) && Intrinsics.areEqual(this.f38009V, rkz.f38009V) && Intrinsics.areEqual(this.olU, rkz.olU) && Intrinsics.areEqual(this.f38008R, rkz.f38008R) && Intrinsics.areEqual(this.DOu, rkz.DOu);
    }

    public final int hashCode() {
        String str = this.f38011b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f38010W;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f38012f9;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sVU;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.gmP;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f38007J;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.PqK;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f38009V;
        int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.olU;
        int hashCode9 = (hashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f38008R;
        int hashCode10 = (hashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.DOu;
        return hashCode10 + (str11 != null ? str11.hashCode() : 0);
    }
}
