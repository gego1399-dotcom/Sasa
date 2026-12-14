package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class WDG {

    /* renamed from: W, reason: collision with root package name */
    public final long f36633W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36634b;
    public final v73 gmP;

    /* renamed from: f9, reason: collision with root package name */
    public Long f36635f9 = null;
    public Long sVU = null;

    public WDG(String str, long j10, v73 v73Var) {
        this.f36634b = str;
        this.f36633W = j10;
        this.gmP = v73Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WDG)) {
            return false;
        }
        WDG wdg = (WDG) obj;
        return Intrinsics.areEqual(this.f36634b, wdg.f36634b) && this.f36633W == wdg.f36633W && Intrinsics.areEqual(this.f36635f9, wdg.f36635f9) && Intrinsics.areEqual(this.sVU, wdg.sVU) && Intrinsics.areEqual(this.gmP, wdg.gmP);
    }

    public final int hashCode() {
        int b7 = lci.b(this.f36633W, this.f36634b.hashCode() * 31, 31);
        Long l10 = this.f36635f9;
        int hashCode = (b7 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.sVU;
        return this.gmP.hashCode() + ((hashCode + (l11 != null ? l11.hashCode() : 0)) * 31);
    }
}
