package com.incognia.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MOB {
    public final ipD DOu;

    /* renamed from: E, reason: collision with root package name */
    public final List f35906E;
    public final String IB;

    /* renamed from: J, reason: collision with root package name */
    public final Long f35907J;
    public final Long PqK;
    public final ArrayList Qs;

    /* renamed from: R, reason: collision with root package name */
    public final Long f35908R;

    /* renamed from: V, reason: collision with root package name */
    public final String f35909V;

    /* renamed from: W, reason: collision with root package name */
    public final String f35910W;

    /* renamed from: Y, reason: collision with root package name */
    public final Boolean f35911Y;

    /* renamed from: b, reason: collision with root package name */
    public final Long f35912b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f35913f9;
    public final Long gmP;

    /* renamed from: n9, reason: collision with root package name */
    public final Long f35914n9;
    public final ArrayList olU;
    public final String sVU;

    public MOB(Long l10, String str, String str2, String str3, Long l11, Long l12, Long l13, String str4, ArrayList arrayList, Long l14, ipD ipd, String str5, ArrayList arrayList2, List list, Long l15, Boolean bool) {
        this.f35912b = l10;
        this.f35910W = str;
        this.f35913f9 = str2;
        this.sVU = str3;
        this.gmP = l11;
        this.f35907J = l12;
        this.PqK = l13;
        this.f35909V = str4;
        this.olU = arrayList;
        this.f35908R = l14;
        this.DOu = ipd;
        this.IB = str5;
        this.Qs = arrayList2;
        this.f35906E = list;
        this.f35914n9 = l15;
        this.f35911Y = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MOB)) {
            return false;
        }
        MOB mob = (MOB) obj;
        return Intrinsics.areEqual(this.f35912b, mob.f35912b) && Intrinsics.areEqual(this.f35910W, mob.f35910W) && Intrinsics.areEqual(this.f35913f9, mob.f35913f9) && Intrinsics.areEqual(this.sVU, mob.sVU) && Intrinsics.areEqual(this.gmP, mob.gmP) && Intrinsics.areEqual(this.f35907J, mob.f35907J) && Intrinsics.areEqual(this.PqK, mob.PqK) && Intrinsics.areEqual(this.f35909V, mob.f35909V) && Intrinsics.areEqual(this.olU, mob.olU) && Intrinsics.areEqual(this.f35908R, mob.f35908R) && Intrinsics.areEqual(this.DOu, mob.DOu) && Intrinsics.areEqual(this.IB, mob.IB) && Intrinsics.areEqual(this.Qs, mob.Qs) && Intrinsics.areEqual(this.f35906E, mob.f35906E) && Intrinsics.areEqual(this.f35914n9, mob.f35914n9) && Intrinsics.areEqual(this.f35911Y, mob.f35911Y);
    }

    public final int hashCode() {
        int hashCode = this.f35912b.hashCode() * 31;
        String str = this.f35910W;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f35913f9;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sVU;
        int hashCode4 = (this.PqK.hashCode() + ((this.f35907J.hashCode() + ((this.gmP.hashCode() + ((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31)) * 31)) * 31;
        String str4 = this.f35909V;
        int hashCode5 = (this.f35908R.hashCode() + ((this.olU.hashCode() + ((hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31)) * 31;
        ipD ipd = this.DOu;
        int hashCode6 = (hashCode5 + (ipd == null ? 0 : ipd.hashCode())) * 31;
        String str5 = this.IB;
        int hashCode7 = (this.Qs.hashCode() + ((hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31)) * 31;
        List list = this.f35906E;
        return this.f35911Y.hashCode() + ((this.f35914n9.hashCode() + ((hashCode7 + (list != null ? list.hashCode() : 0)) * 31)) * 31);
    }
}
