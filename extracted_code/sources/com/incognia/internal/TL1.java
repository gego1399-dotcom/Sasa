package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TL1 {

    /* renamed from: J, reason: collision with root package name */
    public final String f36460J;
    public final Long PqK;

    /* renamed from: V, reason: collision with root package name */
    public final String f36461V;

    /* renamed from: W, reason: collision with root package name */
    public final Long f36462W;

    /* renamed from: b, reason: collision with root package name */
    public final Long f36463b;

    /* renamed from: f9, reason: collision with root package name */
    public final Long f36464f9;
    public final Long gmP;
    public final String sVU;

    public TL1(Long l10, Long l11, Long l12, String str, Long l13, String str2, Long l14, String str3) {
        this.f36463b = l10;
        this.f36462W = l11;
        this.f36464f9 = l12;
        this.sVU = str;
        this.gmP = l13;
        this.f36460J = str2;
        this.PqK = l14;
        this.f36461V = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TL1)) {
            return false;
        }
        TL1 tl1 = (TL1) obj;
        return Intrinsics.areEqual(this.f36463b, tl1.f36463b) && Intrinsics.areEqual(this.f36462W, tl1.f36462W) && Intrinsics.areEqual(this.f36464f9, tl1.f36464f9) && Intrinsics.areEqual(this.sVU, tl1.sVU) && Intrinsics.areEqual(this.gmP, tl1.gmP) && Intrinsics.areEqual(this.f36460J, tl1.f36460J) && Intrinsics.areEqual(this.PqK, tl1.PqK) && Intrinsics.areEqual(this.f36461V, tl1.f36461V);
    }

    public final int hashCode() {
        Long l10 = this.f36463b;
        int hashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.f36462W;
        int hashCode2 = (hashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.f36464f9;
        int hashCode3 = (hashCode2 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str = this.sVU;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Long l13 = this.gmP;
        int hashCode5 = (hashCode4 + (l13 == null ? 0 : l13.hashCode())) * 31;
        String str2 = this.f36460J;
        int hashCode6 = (hashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l14 = this.PqK;
        int hashCode7 = (hashCode6 + (l14 == null ? 0 : l14.hashCode())) * 31;
        String str3 = this.f36461V;
        return hashCode7 + (str3 != null ? str3.hashCode() : 0);
    }
}
