package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Xh {

    /* renamed from: W, reason: collision with root package name */
    public final Double f36732W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36733b;

    /* renamed from: f9, reason: collision with root package name */
    public final Double f36734f9;
    public final String gmP;
    public final String sVU;

    public Xh(String str, Double d7, Double d8, String str2, String str3) {
        this.f36733b = str;
        this.f36732W = d7;
        this.f36734f9 = d8;
        this.sVU = str2;
        this.gmP = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Xh)) {
            return false;
        }
        Xh xh2 = (Xh) obj;
        return Intrinsics.areEqual(this.f36733b, xh2.f36733b) && Intrinsics.areEqual(this.f36732W, xh2.f36732W) && Intrinsics.areEqual(this.f36734f9, xh2.f36734f9) && Intrinsics.areEqual(this.sVU, xh2.sVU) && Intrinsics.areEqual(this.gmP, xh2.gmP);
    }

    public final int hashCode() {
        int hashCode = this.f36733b.hashCode() * 31;
        Double d7 = this.f36732W;
        int hashCode2 = (hashCode + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.f36734f9;
        int hashCode3 = (hashCode2 + (d8 == null ? 0 : d8.hashCode())) * 31;
        String str = this.sVU;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gmP;
        return hashCode4 + (str2 != null ? str2.hashCode() : 0);
    }
}
