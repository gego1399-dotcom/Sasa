package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class G4 {
    public final Boolean DOu;
    public final Boolean IB;

    /* renamed from: J, reason: collision with root package name */
    public final ArrayList f35537J;
    public final Integer PqK;

    /* renamed from: R, reason: collision with root package name */
    public final ArrayList f35538R;

    /* renamed from: V, reason: collision with root package name */
    public final String f35539V;

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f35540W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35541b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f35542f9;
    public final String gmP;
    public final String olU;
    public final s1p sVU;

    public G4(String str, ArrayList arrayList, String str2, s1p s1pVar, String str3, ArrayList arrayList2, Integer num, String str4, String str5, ArrayList arrayList3, Boolean bool, Boolean bool2) {
        this.f35541b = str;
        this.f35540W = arrayList;
        this.f35542f9 = str2;
        this.sVU = s1pVar;
        this.gmP = str3;
        this.f35537J = arrayList2;
        this.PqK = num;
        this.f35539V = str4;
        this.olU = str5;
        this.f35538R = arrayList3;
        this.DOu = bool;
        this.IB = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G4)) {
            return false;
        }
        G4 g42 = (G4) obj;
        return Intrinsics.areEqual(this.f35541b, g42.f35541b) && Intrinsics.areEqual(this.f35540W, g42.f35540W) && Intrinsics.areEqual(this.f35542f9, g42.f35542f9) && Intrinsics.areEqual(this.sVU, g42.sVU) && Intrinsics.areEqual(this.gmP, g42.gmP) && Intrinsics.areEqual(this.f35537J, g42.f35537J) && Intrinsics.areEqual(this.PqK, g42.PqK) && Intrinsics.areEqual(this.f35539V, g42.f35539V) && Intrinsics.areEqual(this.olU, g42.olU) && Intrinsics.areEqual(this.f35538R, g42.f35538R) && Intrinsics.areEqual(this.DOu, g42.DOu) && Intrinsics.areEqual(this.IB, g42.IB);
    }

    public final int hashCode() {
        String str = this.f35541b;
        int hashCode = (this.f35540W.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.f35542f9;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        s1p s1pVar = this.sVU;
        int hashCode3 = (hashCode2 + (s1pVar == null ? 0 : s1pVar.hashCode())) * 31;
        String str3 = this.gmP;
        int hashCode4 = (this.f35537J.hashCode() + ((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        Integer num = this.PqK;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.f35539V;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.olU;
        int hashCode7 = (this.f35538R.hashCode() + ((hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31)) * 31;
        Boolean bool = this.DOu;
        int hashCode8 = (hashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.IB;
        return hashCode8 + (bool2 != null ? bool2.hashCode() : 0);
    }
}
