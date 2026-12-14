package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class L3 extends Exception {

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f35828b;

    public L3(Throwable th2) {
        super("Reason: SDK Internal error");
        this.f35828b = th2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof L3) && Intrinsics.areEqual(this.f35828b, ((L3) obj).f35828b);
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f35828b;
    }

    public final int hashCode() {
        Throwable th2 = this.f35828b;
        if (th2 == null) {
            return 0;
        }
        return th2.hashCode();
    }
}
