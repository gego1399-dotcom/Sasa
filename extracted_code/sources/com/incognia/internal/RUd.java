package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RUd {
    public final Long DOu;
    public final Long IB;

    /* renamed from: J, reason: collision with root package name */
    public final Long f36337J;
    public final Long PqK;

    /* renamed from: R, reason: collision with root package name */
    public final Long f36338R;

    /* renamed from: V, reason: collision with root package name */
    public final Long f36339V;

    /* renamed from: W, reason: collision with root package name */
    public final Long f36340W;

    /* renamed from: b, reason: collision with root package name */
    public final Long f36341b;

    /* renamed from: f9, reason: collision with root package name */
    public final Long f36342f9;
    public final Long gmP;
    public final Long olU;
    public final Long sVU;

    public RUd(Long l10, Long l11, Long l12, Long l13, Long l14, Long l15, Long l16, Long l17, Long l18, Long l19, Long l20, Long l21) {
        this.f36341b = l10;
        this.f36340W = l11;
        this.f36342f9 = l12;
        this.sVU = l13;
        this.gmP = l14;
        this.f36337J = l15;
        this.PqK = l16;
        this.f36339V = l17;
        this.olU = l18;
        this.f36338R = l19;
        this.DOu = l20;
        this.IB = l21;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RUd)) {
            return false;
        }
        RUd rUd = (RUd) obj;
        return Intrinsics.areEqual(this.f36341b, rUd.f36341b) && Intrinsics.areEqual(this.f36340W, rUd.f36340W) && Intrinsics.areEqual(this.f36342f9, rUd.f36342f9) && Intrinsics.areEqual(this.sVU, rUd.sVU) && Intrinsics.areEqual(this.gmP, rUd.gmP) && Intrinsics.areEqual(this.f36337J, rUd.f36337J) && Intrinsics.areEqual(this.PqK, rUd.PqK) && Intrinsics.areEqual(this.f36339V, rUd.f36339V) && Intrinsics.areEqual(this.olU, rUd.olU) && Intrinsics.areEqual(this.f36338R, rUd.f36338R) && Intrinsics.areEqual(this.DOu, rUd.DOu) && Intrinsics.areEqual(this.IB, rUd.IB);
    }

    public final int hashCode() {
        Long l10 = this.f36341b;
        int hashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.f36340W;
        int hashCode2 = (hashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.f36342f9;
        int hashCode3 = (hashCode2 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.sVU;
        int hashCode4 = (hashCode3 + (l13 == null ? 0 : l13.hashCode())) * 31;
        Long l14 = this.gmP;
        int hashCode5 = (hashCode4 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Long l15 = this.f36337J;
        int hashCode6 = (hashCode5 + (l15 == null ? 0 : l15.hashCode())) * 31;
        Long l16 = this.PqK;
        int hashCode7 = (hashCode6 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.f36339V;
        int hashCode8 = (hashCode7 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.olU;
        int hashCode9 = (hashCode8 + (l18 == null ? 0 : l18.hashCode())) * 31;
        Long l19 = this.f36338R;
        int hashCode10 = (hashCode9 + (l19 == null ? 0 : l19.hashCode())) * 31;
        Long l20 = this.DOu;
        int hashCode11 = (hashCode10 + (l20 == null ? 0 : l20.hashCode())) * 31;
        Long l21 = this.IB;
        return hashCode11 + (l21 != null ? l21.hashCode() : 0);
    }
}
