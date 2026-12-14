package com.incognia.internal;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BGx {
    public final Float DOu;

    /* renamed from: E, reason: collision with root package name */
    public final String f35192E;
    public final String IB;

    /* renamed from: J, reason: collision with root package name */
    public final Double f35193J;
    public final Float PqK;
    public final Boolean Qs;

    /* renamed from: R, reason: collision with root package name */
    public final Float f35194R;

    /* renamed from: V, reason: collision with root package name */
    public final Float f35195V;

    /* renamed from: W, reason: collision with root package name */
    public final double f35196W;

    /* renamed from: b, reason: collision with root package name */
    public final double f35197b;

    /* renamed from: f9, reason: collision with root package name */
    public final float f35198f9;
    public final boolean gmP;

    /* renamed from: n9, reason: collision with root package name */
    public final Integer f35199n9;
    public final Float olU;
    public final long sVU;

    public BGx(double d7, double d8, float f6, long j10, boolean z5, Double d10, Float f10, Float f11, Float f12, Float f13, Float f14, String str, Boolean bool, String str2, Integer num) {
        this.f35197b = d7;
        this.f35196W = d8;
        this.f35198f9 = f6;
        this.sVU = j10;
        this.gmP = z5;
        this.f35193J = d10;
        this.PqK = f10;
        this.f35195V = f11;
        this.olU = f12;
        this.f35194R = f13;
        this.DOu = f14;
        this.IB = str;
        this.Qs = bool;
        this.f35192E = str2;
        this.f35199n9 = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BGx)) {
            return false;
        }
        BGx bGx = (BGx) obj;
        return Double.compare(this.f35197b, bGx.f35197b) == 0 && Double.compare(this.f35196W, bGx.f35196W) == 0 && Float.compare(this.f35198f9, bGx.f35198f9) == 0 && this.sVU == bGx.sVU && this.gmP == bGx.gmP && Intrinsics.areEqual(this.f35193J, bGx.f35193J) && Intrinsics.areEqual(this.PqK, bGx.PqK) && Intrinsics.areEqual(this.f35195V, bGx.f35195V) && Intrinsics.areEqual(this.olU, bGx.olU) && Intrinsics.areEqual(this.f35194R, bGx.f35194R) && Intrinsics.areEqual(this.DOu, bGx.DOu) && Intrinsics.areEqual(this.IB, bGx.IB) && Intrinsics.areEqual(this.Qs, bGx.Qs) && Intrinsics.areEqual(this.f35192E, bGx.f35192E) && Intrinsics.areEqual(this.f35199n9, bGx.f35199n9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int b7 = lci.b(this.sVU, AbstractC0032a.c(this.f35198f9, AbstractC0032a.b(this.f35196W, Double.hashCode(this.f35197b) * 31, 31), 31), 31);
        boolean z5 = this.gmP;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        int i11 = (b7 + i10) * 31;
        Double d7 = this.f35193J;
        int hashCode = (i11 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Float f6 = this.PqK;
        int hashCode2 = (hashCode + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f10 = this.f35195V;
        int hashCode3 = (hashCode2 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Float f11 = this.olU;
        int hashCode4 = (hashCode3 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Float f12 = this.f35194R;
        int hashCode5 = (hashCode4 + (f12 == null ? 0 : f12.hashCode())) * 31;
        Float f13 = this.DOu;
        int hashCode6 = (hashCode5 + (f13 == null ? 0 : f13.hashCode())) * 31;
        String str = this.IB;
        int hashCode7 = (hashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.Qs;
        int hashCode8 = (hashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.f35192E;
        int hashCode9 = (hashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f35199n9;
        return hashCode9 + (num != null ? num.hashCode() : 0);
    }
}
