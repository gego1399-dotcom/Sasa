package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Nh implements L46 {

    /* renamed from: b, reason: collision with root package name */
    public final U91 f36033b;

    public Nh(U91 u91) {
        this.f36033b = u91;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Nh) && Intrinsics.areEqual(this.f36033b, ((Nh) obj).f36033b);
    }

    public final int hashCode() {
        return this.f36033b.hashCode();
    }
}
