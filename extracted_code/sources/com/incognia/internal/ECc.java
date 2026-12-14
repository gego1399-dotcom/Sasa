package com.incognia.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ECc {

    /* renamed from: J, reason: collision with root package name */
    public final String f35375J;
    public final RuF PqK;

    /* renamed from: V, reason: collision with root package name */
    public final List f35376V;

    /* renamed from: W, reason: collision with root package name */
    public final Integer f35377W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35378b;

    /* renamed from: f9, reason: collision with root package name */
    public final Boolean f35379f9;
    public final String gmP;
    public final zJO olU;
    public final Long sVU;

    public ECc(String str, Integer num, Boolean bool, Long l10, String str2, String str3, RuF ruF, List list, zJO zjo) {
        this.f35378b = str;
        this.f35377W = num;
        this.f35379f9 = bool;
        this.sVU = l10;
        this.gmP = str2;
        this.f35375J = str3;
        this.PqK = ruF;
        this.f35376V = list;
        this.olU = zjo;
    }

    public final boolean b() {
        String str = this.f35378b;
        if (str != null && str.length() != 0) {
            return true;
        }
        String str2 = this.f35375J;
        return ((str2 == null || str2.length() == 0) && this.sVU == null && this.f35377W == null && this.f35379f9 == null && this.gmP == null && this.PqK == null && this.f35376V == null && this.olU == null) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECc)) {
            return false;
        }
        ECc eCc = (ECc) obj;
        return Intrinsics.areEqual(this.f35378b, eCc.f35378b) && Intrinsics.areEqual(this.f35377W, eCc.f35377W) && Intrinsics.areEqual(this.f35379f9, eCc.f35379f9) && Intrinsics.areEqual(this.sVU, eCc.sVU) && Intrinsics.areEqual(this.gmP, eCc.gmP) && Intrinsics.areEqual(this.f35375J, eCc.f35375J) && Intrinsics.areEqual(this.PqK, eCc.PqK) && Intrinsics.areEqual(this.f35376V, eCc.f35376V) && Intrinsics.areEqual(this.olU, eCc.olU);
    }

    public final int hashCode() {
        String str = this.f35378b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f35377W;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f35379f9;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l10 = this.sVU;
        int hashCode4 = (hashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str2 = this.gmP;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f35375J;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        RuF ruF = this.PqK;
        int hashCode7 = (hashCode6 + (ruF == null ? 0 : ruF.hashCode())) * 31;
        List list = this.f35376V;
        int hashCode8 = (hashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        zJO zjo = this.olU;
        return hashCode8 + (zjo != null ? zjo.hashCode() : 0);
    }
}
