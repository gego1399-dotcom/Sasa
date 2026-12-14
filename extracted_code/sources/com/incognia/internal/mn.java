package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class mn extends Oe5 {

    /* renamed from: W, reason: collision with root package name */
    public final String f37709W;

    public mn(String str) {
        super(Rh.C.p("Data Exception: missing permission to collect ", str));
        this.f37709W = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mn) && Intrinsics.areEqual(this.f37709W, ((mn) obj).f37709W);
    }

    public final int hashCode() {
        return this.f37709W.hashCode();
    }
}
