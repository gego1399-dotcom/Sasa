package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TYz extends Oe5 {

    /* renamed from: W, reason: collision with root package name */
    public final String f36472W;

    public TYz(String str) {
        super(Rh.C.p("Data Exception: no new data available for ", str));
        this.f36472W = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TYz) && Intrinsics.areEqual(this.f36472W, ((TYz) obj).f36472W);
    }

    public final int hashCode() {
        return this.f36472W.hashCode();
    }
}
