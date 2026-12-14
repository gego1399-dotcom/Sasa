package x7;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: x7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5191a extends d {

    /* renamed from: a, reason: collision with root package name */
    public final Exception f57466a;

    public C5191a(Exception exc) {
        this.f57466a = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5191a) && Intrinsics.areEqual(this.f57466a, ((C5191a) obj).f57466a);
    }

    public final int hashCode() {
        return this.f57466a.hashCode();
    }

    public final String toString() {
        return "InternalError(throwable=" + this.f57466a + ")";
    }
}
