package com.incognia.internal;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AI {
    public static final long PqK = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ int f35133V = 0;

    /* renamed from: J, reason: collision with root package name */
    public final Boolean f35134J;

    /* renamed from: W, reason: collision with root package name */
    public final Boolean f35135W;

    /* renamed from: b, reason: collision with root package name */
    public final Long f35136b;

    /* renamed from: f9, reason: collision with root package name */
    public final Boolean f35137f9;
    public final Boolean gmP;
    public final ArrayList sVU;

    public AI(Long l10, Boolean bool, Boolean bool2, ArrayList arrayList, Boolean bool3, Boolean bool4) {
        this.f35136b = l10;
        this.f35135W = bool;
        this.f35137f9 = bool2;
        this.sVU = arrayList;
        this.gmP = bool3;
        this.f35134J = bool4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AI)) {
            return false;
        }
        AI ai2 = (AI) obj;
        return Intrinsics.areEqual(this.f35136b, ai2.f35136b) && Intrinsics.areEqual(this.f35135W, ai2.f35135W) && Intrinsics.areEqual(this.f35137f9, ai2.f35137f9) && Intrinsics.areEqual(this.sVU, ai2.sVU) && Intrinsics.areEqual(this.gmP, ai2.gmP) && Intrinsics.areEqual(this.f35134J, ai2.f35134J);
    }

    public final int hashCode() {
        Long l10 = this.f35136b;
        int hashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Boolean bool = this.f35135W;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f35137f9;
        int hashCode3 = (hashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        ArrayList arrayList = this.sVU;
        int hashCode4 = (hashCode3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Boolean bool3 = this.gmP;
        int hashCode5 = (hashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.f35134J;
        return hashCode5 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public /* synthetic */ AI(Long l10, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i10) {
        this(l10, bool, bool2, (ArrayList) null, bool3, (i10 & 32) != 0 ? null : bool4);
    }
}
