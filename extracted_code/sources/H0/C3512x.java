package h0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: h0.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3512x {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC3509u f45978a;

    public C3512x(InterfaceC3509u interfaceC3509u) {
        this.f45978a = interfaceC3509u;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3512x) {
            return Intrinsics.areEqual(this.f45978a, ((C3512x) obj).f45978a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f45978a.hashCode() * 31;
    }
}
