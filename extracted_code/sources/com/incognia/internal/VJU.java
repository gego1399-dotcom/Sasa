package com.incognia.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VJU {

    /* renamed from: J, reason: collision with root package name */
    public final String f36562J;
    public final List PqK;

    /* renamed from: W, reason: collision with root package name */
    public final Long f36563W;

    /* renamed from: b, reason: collision with root package name */
    public final Long f36564b;

    /* renamed from: f9, reason: collision with root package name */
    public final Long f36565f9;
    public final int gmP;
    public final String sVU;

    public VJU(Long l10, Long l11, Long l12, String str, int i10, String str2, List list) {
        this.f36564b = l10;
        this.f36563W = l11;
        this.f36565f9 = l12;
        this.sVU = str;
        this.gmP = i10;
        this.f36562J = str2;
        this.PqK = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VJU)) {
            return false;
        }
        VJU vju = (VJU) obj;
        return Intrinsics.areEqual(this.f36564b, vju.f36564b) && Intrinsics.areEqual(this.f36563W, vju.f36563W) && Intrinsics.areEqual(this.f36565f9, vju.f36565f9) && Intrinsics.areEqual(this.sVU, vju.sVU) && this.gmP == vju.gmP && Intrinsics.areEqual(this.f36562J, vju.f36562J) && Intrinsics.areEqual(this.PqK, vju.PqK);
    }

    public final int hashCode() {
        Long l10 = this.f36564b;
        int hashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.f36563W;
        int hashCode2 = (hashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.f36565f9;
        int hashCode3 = (hashCode2 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str = this.sVU;
        int b7 = ZnG.b(this.gmP, (hashCode3 + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.f36562J;
        int hashCode4 = (b7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.PqK;
        return hashCode4 + (list != null ? list.hashCode() : 0);
    }

    public /* synthetic */ VJU(Long l10, Long l11, Long l12, int i10, String str, List list, int i11) {
        this((i11 & 1) != 0 ? null : l10, (i11 & 2) != 0 ? null : l11, (i11 & 4) != 0 ? null : l12, (String) null, i10, str, (i11 & 64) != 0 ? null : list);
    }
}
