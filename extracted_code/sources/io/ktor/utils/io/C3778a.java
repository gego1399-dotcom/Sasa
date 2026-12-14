package io.ktor.utils.io;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.ktor.utils.io.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3778a implements InterfaceC3784g {

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f47667b;

    public C3778a(Throwable th2) {
        this.f47667b = th2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3778a) && Intrinsics.areEqual(this.f47667b, ((C3778a) obj).f47667b);
    }

    public final int hashCode() {
        Throwable th2 = this.f47667b;
        if (th2 == null) {
            return 0;
        }
        return th2.hashCode();
    }

    public final String toString() {
        return "Closed(cause=" + this.f47667b + ')';
    }
}
