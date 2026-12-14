package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class uK {

    /* renamed from: W, reason: collision with root package name */
    public final VXt f38253W;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f38254b;

    public uK(Boolean bool, VXt vXt) {
        this.f38254b = bool;
        this.f38253W = vXt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uK)) {
            return false;
        }
        uK uKVar = (uK) obj;
        return Intrinsics.areEqual(this.f38254b, uKVar.f38254b) && Intrinsics.areEqual(this.f38253W, uKVar.f38253W);
    }

    public final int hashCode() {
        Boolean bool = this.f38254b;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        VXt vXt = this.f38253W;
        return hashCode + (vXt != null ? vXt.hashCode() : 0);
    }
}
