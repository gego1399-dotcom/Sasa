package com.incognia.internal;

import A.B;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DdD {
    public final String DOu;

    /* renamed from: E, reason: collision with root package name */
    public final String f35325E;
    public final long FL;
    public final String IB;

    /* renamed from: J, reason: collision with root package name */
    public final String f35326J;

    /* renamed from: L, reason: collision with root package name */
    public final String f35327L;

    /* renamed from: P, reason: collision with root package name */
    public final List f35328P;
    public final String PqK;
    public final String Qs;

    /* renamed from: R, reason: collision with root package name */
    public final String f35329R;

    /* renamed from: V, reason: collision with root package name */
    public final String f35330V;

    /* renamed from: W, reason: collision with root package name */
    public final String f35331W;

    /* renamed from: Y, reason: collision with root package name */
    public final List f35332Y;
    public final String a2F;
    public final String ar;

    /* renamed from: b, reason: collision with root package name */
    public final String f35333b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f35334f9;
    public final String gmP;

    /* renamed from: n9, reason: collision with root package name */
    public final List f35335n9;
    public final Integer olU;
    public final String sVU;

    public DdD(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, String str10, String str11, String str12, String str13, List list, List list2, List list3, String str14, long j10, String str15, String str16) {
        this.f35333b = str;
        this.f35331W = str2;
        this.f35334f9 = str3;
        this.sVU = str4;
        this.gmP = str5;
        this.f35326J = str6;
        this.PqK = str7;
        this.f35330V = str8;
        this.olU = num;
        this.f35329R = str9;
        this.DOu = str10;
        this.IB = str11;
        this.Qs = str12;
        this.f35325E = str13;
        this.f35335n9 = list;
        this.f35332Y = list2;
        this.f35328P = list3;
        this.f35327L = str14;
        this.FL = j10;
        this.ar = str15;
        this.a2F = str16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DdD)) {
            return false;
        }
        DdD ddD = (DdD) obj;
        return Intrinsics.areEqual(this.f35333b, ddD.f35333b) && Intrinsics.areEqual(this.f35331W, ddD.f35331W) && Intrinsics.areEqual(this.f35334f9, ddD.f35334f9) && Intrinsics.areEqual(this.sVU, ddD.sVU) && Intrinsics.areEqual(this.gmP, ddD.gmP) && Intrinsics.areEqual(this.f35326J, ddD.f35326J) && Intrinsics.areEqual(this.PqK, ddD.PqK) && Intrinsics.areEqual(this.f35330V, ddD.f35330V) && Intrinsics.areEqual(this.olU, ddD.olU) && Intrinsics.areEqual(this.f35329R, ddD.f35329R) && Intrinsics.areEqual(this.DOu, ddD.DOu) && Intrinsics.areEqual(this.IB, ddD.IB) && Intrinsics.areEqual(this.Qs, ddD.Qs) && Intrinsics.areEqual(this.f35325E, ddD.f35325E) && Intrinsics.areEqual(this.f35335n9, ddD.f35335n9) && Intrinsics.areEqual(this.f35332Y, ddD.f35332Y) && Intrinsics.areEqual(this.f35328P, ddD.f35328P) && Intrinsics.areEqual(this.f35327L, ddD.f35327L) && this.FL == ddD.FL && Intrinsics.areEqual(this.ar, ddD.ar) && Intrinsics.areEqual(this.a2F, ddD.a2F);
    }

    public final int hashCode() {
        String str = this.f35333b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f35331W;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f35334f9;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sVU;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.gmP;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f35326J;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.PqK;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f35330V;
        int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.olU;
        int hashCode9 = (hashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        String str9 = this.f35329R;
        int hashCode10 = (hashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.DOu;
        int hashCode11 = (hashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.IB;
        int hashCode12 = (hashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.Qs;
        int hashCode13 = (hashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.f35325E;
        int g8 = B.g((hashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31, 31, this.f35335n9);
        List list = this.f35332Y;
        int hashCode14 = (g8 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f35328P;
        int hashCode15 = (hashCode14 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str14 = this.f35327L;
        int b7 = lci.b(this.FL, (hashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31, 31);
        String str15 = this.ar;
        int hashCode16 = (b7 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.a2F;
        return hashCode16 + (str16 != null ? str16.hashCode() : 0);
    }
}
