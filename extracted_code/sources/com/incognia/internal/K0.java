package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class K0 {

    /* renamed from: J, reason: collision with root package name */
    public final Long f35766J;
    public final Long PqK;

    /* renamed from: W, reason: collision with root package name */
    public final Boolean f35767W;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f35768b;

    /* renamed from: f9, reason: collision with root package name */
    public final Long f35769f9;
    public final Boolean gmP;
    public final Long sVU;

    public K0(boolean z5, Boolean bool, Long l10, Long l11, Boolean bool2, Long l12, Long l13) {
        this.f35768b = z5;
        this.f35767W = bool;
        this.f35769f9 = l10;
        this.sVU = l11;
        this.gmP = bool2;
        this.f35766J = l12;
        this.PqK = l13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K0)) {
            return false;
        }
        K0 k02 = (K0) obj;
        return this.f35768b == k02.f35768b && Intrinsics.areEqual(this.f35767W, k02.f35767W) && Intrinsics.areEqual(this.f35769f9, k02.f35769f9) && Intrinsics.areEqual(this.sVU, k02.sVU) && Intrinsics.areEqual(this.gmP, k02.gmP) && Intrinsics.areEqual(this.f35766J, k02.f35766J) && Intrinsics.areEqual(this.PqK, k02.PqK);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    public final int hashCode() {
        boolean z5 = this.f35768b;
        ?? r02 = z5;
        if (z5) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        Boolean bool = this.f35767W;
        int hashCode = (i10 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l10 = this.f35769f9;
        int hashCode2 = (hashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.sVU;
        int hashCode3 = (hashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Boolean bool2 = this.gmP;
        int hashCode4 = (hashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l12 = this.f35766J;
        int hashCode5 = (hashCode4 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.PqK;
        return hashCode5 + (l13 != null ? l13.hashCode() : 0);
    }
}
