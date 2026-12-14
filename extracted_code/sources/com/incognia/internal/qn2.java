package com.incognia.internal;

import A.B;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class qn2 {

    /* renamed from: J, reason: collision with root package name */
    public final String f37959J;
    public final List PqK;

    /* renamed from: V, reason: collision with root package name */
    public final Long f37960V;

    /* renamed from: W, reason: collision with root package name */
    public final String f37961W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37962b;

    /* renamed from: f9, reason: collision with root package name */
    public final String f37963f9;
    public final Long gmP;
    public final Integer sVU;

    public qn2(String str, String str2, String str3, Integer num, Long l10, String str4, List list, Long l11) {
        this.f37962b = str;
        this.f37961W = str2;
        this.f37963f9 = str3;
        this.sVU = num;
        this.gmP = l10;
        this.f37959J = str4;
        this.PqK = list;
        this.f37960V = l11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qn2)) {
            return false;
        }
        qn2 qn2Var = (qn2) obj;
        return Intrinsics.areEqual(this.f37962b, qn2Var.f37962b) && Intrinsics.areEqual(this.f37961W, qn2Var.f37961W) && Intrinsics.areEqual(this.f37963f9, qn2Var.f37963f9) && Intrinsics.areEqual(this.sVU, qn2Var.sVU) && Intrinsics.areEqual(this.gmP, qn2Var.gmP) && Intrinsics.areEqual(this.f37959J, qn2Var.f37959J) && Intrinsics.areEqual(this.PqK, qn2Var.PqK) && Intrinsics.areEqual(this.f37960V, qn2Var.f37960V);
    }

    public final int hashCode() {
        String str = this.f37962b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f37961W;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f37963f9;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.sVU;
        int hashCode4 = (this.gmP.hashCode() + ((hashCode3 + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        String str4 = this.f37959J;
        int g8 = B.g((((hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + 1) * 31, 31, this.PqK);
        Long l10 = this.f37960V;
        return g8 + (l10 != null ? l10.hashCode() : 0);
    }
}
