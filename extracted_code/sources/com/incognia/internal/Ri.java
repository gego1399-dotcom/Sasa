package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Ri implements L46 {

    /* renamed from: b, reason: collision with root package name */
    public final nD f36354b;

    public Ri(nD nDVar) {
        this.f36354b = nDVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Ri) && Intrinsics.areEqual(this.f36354b, ((Ri) obj).f36354b);
    }

    public final int hashCode() {
        return this.f36354b.hashCode();
    }
}
