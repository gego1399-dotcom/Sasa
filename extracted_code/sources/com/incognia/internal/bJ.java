package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class bJ extends Oe5 {

    /* renamed from: W, reason: collision with root package name */
    public final String f36962W;

    public bJ(String str) {
        super(Rh.C.p("Data Exception: collection disabled for ", str));
        this.f36962W = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bJ) && Intrinsics.areEqual(this.f36962W, ((bJ) obj).f36962W);
    }

    public final int hashCode() {
        return this.f36962W.hashCode();
    }
}
