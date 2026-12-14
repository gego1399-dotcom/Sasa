package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FCF {

    /* renamed from: W, reason: collision with root package name */
    public final Boolean f35437W;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f35438b;

    public FCF(Boolean bool, Boolean bool2) {
        this.f35438b = bool;
        this.f35437W = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FCF)) {
            return false;
        }
        FCF fcf = (FCF) obj;
        return Intrinsics.areEqual(this.f35438b, fcf.f35438b) && Intrinsics.areEqual(this.f35437W, fcf.f35437W);
    }

    public final int hashCode() {
        Boolean bool = this.f35438b;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f35437W;
        return hashCode + (bool2 != null ? bool2.hashCode() : 0);
    }
}
