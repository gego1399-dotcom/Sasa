package r9;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: r9.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4704b implements InterfaceC4706d {

    /* renamed from: a, reason: collision with root package name */
    public final Exception f54535a;

    public C4704b(Exception exc) {
        this.f54535a = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4704b) && Intrinsics.areEqual(this.f54535a, ((C4704b) obj).f54535a);
    }

    public final int hashCode() {
        return this.f54535a.hashCode();
    }

    public final String toString() {
        return "LaunchFailed(error=" + this.f54535a + ")";
    }
}
