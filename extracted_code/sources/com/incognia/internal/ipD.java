package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ipD {

    /* renamed from: J, reason: collision with root package name */
    public final Integer f37426J;
    public final Integer PqK;

    /* renamed from: V, reason: collision with root package name */
    public final Boolean f37427V;

    /* renamed from: W, reason: collision with root package name */
    public final String f37428W;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f37429b;

    /* renamed from: f9, reason: collision with root package name */
    public final Integer f37430f9;
    public final Boolean gmP;
    public final Long olU;
    public final String sVU;

    public ipD(Integer num, String str, Integer num2, String str2, Boolean bool, Integer num3, Integer num4, Boolean bool2, Long l10) {
        this.f37429b = num;
        this.f37428W = str;
        this.f37430f9 = num2;
        this.sVU = str2;
        this.gmP = bool;
        this.f37426J = num3;
        this.PqK = num4;
        this.f37427V = bool2;
        this.olU = l10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ipD)) {
            return false;
        }
        ipD ipd = (ipD) obj;
        return Intrinsics.areEqual(this.f37429b, ipd.f37429b) && Intrinsics.areEqual(this.f37428W, ipd.f37428W) && Intrinsics.areEqual(this.f37430f9, ipd.f37430f9) && Intrinsics.areEqual(this.sVU, ipd.sVU) && Intrinsics.areEqual(this.gmP, ipd.gmP) && Intrinsics.areEqual(this.f37426J, ipd.f37426J) && Intrinsics.areEqual(this.PqK, ipd.PqK) && Intrinsics.areEqual(this.f37427V, ipd.f37427V) && Intrinsics.areEqual(this.olU, ipd.olU);
    }

    public final int hashCode() {
        Integer num = this.f37429b;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f37428W;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.f37430f9;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.sVU;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.gmP;
        int hashCode5 = (hashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num3 = this.f37426J;
        int hashCode6 = (hashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.PqK;
        int hashCode7 = (hashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool2 = this.f37427V;
        int hashCode8 = (hashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l10 = this.olU;
        return hashCode8 + (l10 != null ? l10.hashCode() : 0);
    }
}
