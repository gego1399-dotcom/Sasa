package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class KcS extends Oe5 {

    /* renamed from: W, reason: collision with root package name */
    public final String f35801W;

    public KcS(String str) {
        super(Rh.C.p("Data Exception: SDK stopped. Failure collecting ", str));
        this.f35801W = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KcS) && Intrinsics.areEqual(this.f35801W, ((KcS) obj).f35801W);
    }

    public final int hashCode() {
        return this.f35801W.hashCode();
    }
}
