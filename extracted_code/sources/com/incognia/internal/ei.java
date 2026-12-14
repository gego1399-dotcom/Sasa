package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ei extends Oe5 {

    /* renamed from: W, reason: collision with root package name */
    public final String f37176W;

    public ei(String str) {
        super(Rh.C.p("Data Exception: timeout obtaining ", str));
        this.f37176W = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ei) && Intrinsics.areEqual(this.f37176W, ((ei) obj).f37176W);
    }

    public final int hashCode() {
        return this.f37176W.hashCode();
    }
}
