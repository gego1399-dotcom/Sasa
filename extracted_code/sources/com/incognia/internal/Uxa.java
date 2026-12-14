package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Uxa {

    /* renamed from: J, reason: collision with root package name */
    public final ipD f36535J;

    /* renamed from: W, reason: collision with root package name */
    public final String f36536W;

    /* renamed from: b, reason: collision with root package name */
    public final Long f36537b;

    /* renamed from: f9, reason: collision with root package name */
    public final Long f36538f9;
    public final Long gmP;
    public final ArrayList sVU;

    public Uxa(Long l10, String str, Long l11, ArrayList arrayList, Long l12, ipD ipd) {
        this.f36537b = l10;
        this.f36536W = str;
        this.f36538f9 = l11;
        this.sVU = arrayList;
        this.gmP = l12;
        this.f36535J = ipd;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Uxa)) {
            return false;
        }
        Uxa uxa = (Uxa) obj;
        return Intrinsics.areEqual(this.f36537b, uxa.f36537b) && Intrinsics.areEqual(this.f36536W, uxa.f36536W) && Intrinsics.areEqual(this.f36538f9, uxa.f36538f9) && Intrinsics.areEqual(this.sVU, uxa.sVU) && Intrinsics.areEqual(this.gmP, uxa.gmP) && Intrinsics.areEqual(this.f36535J, uxa.f36535J);
    }

    public final int hashCode() {
        Long l10 = this.f36537b;
        int hashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.f36536W;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l11 = this.f36538f9;
        int hashCode3 = (hashCode2 + (l11 == null ? 0 : l11.hashCode())) * 31;
        ArrayList arrayList = this.sVU;
        int hashCode4 = (hashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Long l12 = this.gmP;
        int hashCode5 = (hashCode4 + (l12 == null ? 0 : l12.hashCode())) * 31;
        ipD ipd = this.f36535J;
        return hashCode5 + (ipd != null ? ipd.hashCode() : 0);
    }
}
