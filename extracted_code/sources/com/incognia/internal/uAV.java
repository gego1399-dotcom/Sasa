package com.incognia.internal;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class uAV extends Oe5 {

    /* renamed from: W, reason: collision with root package name */
    public final String f38243W;

    public uAV(String str) {
        super(B.m("Data Exception: producer for ", str, " is busy"));
        this.f38243W = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uAV) && Intrinsics.areEqual(this.f38243W, ((uAV) obj).f38243W);
    }

    public final int hashCode() {
        return this.f38243W.hashCode();
    }
}
