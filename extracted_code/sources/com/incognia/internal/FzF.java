package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class FzF {

    /* renamed from: W, reason: collision with root package name */
    public final zm f35531W;

    /* renamed from: b, reason: collision with root package name */
    public final k7Q f35532b;

    public FzF(k7Q k7q, zm zmVar) {
        this.f35532b = k7q;
        this.f35531W = zmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FzF)) {
            return false;
        }
        FzF fzF = (FzF) obj;
        return Intrinsics.areEqual(this.f35532b, fzF.f35532b) && Intrinsics.areEqual(this.f35531W, fzF.f35531W);
    }

    public final int hashCode() {
        k7Q k7q = this.f35532b;
        int hashCode = (k7q == null ? 0 : k7q.hashCode()) * 31;
        zm zmVar = this.f35531W;
        return hashCode + (zmVar != null ? zmVar.hashCode() : 0);
    }
}
