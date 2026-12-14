package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zMr {

    /* renamed from: J, reason: collision with root package name */
    public final Long f38732J;
    public final Long PqK;

    /* renamed from: W, reason: collision with root package name */
    public final String f38733W;

    /* renamed from: b, reason: collision with root package name */
    public final Long f38734b;

    /* renamed from: f9, reason: collision with root package name */
    public final ArrayList f38735f9;
    public final ArrayList gmP;
    public final ArrayList sVU;

    public zMr(Long l10, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Long l11, Long l12) {
        this.f38734b = l10;
        this.f38733W = str;
        this.f38735f9 = arrayList;
        this.sVU = arrayList2;
        this.gmP = arrayList3;
        this.f38732J = l11;
        this.PqK = l12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zMr)) {
            return false;
        }
        zMr zmr = (zMr) obj;
        return Intrinsics.areEqual(this.f38734b, zmr.f38734b) && Intrinsics.areEqual(this.f38733W, zmr.f38733W) && Intrinsics.areEqual(this.f38735f9, zmr.f38735f9) && Intrinsics.areEqual(this.sVU, zmr.sVU) && Intrinsics.areEqual(this.gmP, zmr.gmP) && Intrinsics.areEqual(this.f38732J, zmr.f38732J) && Intrinsics.areEqual(this.PqK, zmr.PqK);
    }

    public final int hashCode() {
        int hashCode = this.f38734b.hashCode() * 31;
        String str = this.f38733W;
        return this.PqK.hashCode() + ((this.f38732J.hashCode() + ((this.gmP.hashCode() + ((this.sVU.hashCode() + ((this.f38735f9.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31);
    }
}
