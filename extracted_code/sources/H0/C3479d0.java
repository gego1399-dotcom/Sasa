package h0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: h0.d0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3479d0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f45785a;

    public C3479d0(String str) {
        this.f45785a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3479d0) && Intrinsics.areEqual(this.f45785a, ((C3479d0) obj).f45785a);
    }

    public final int hashCode() {
        return this.f45785a.hashCode();
    }

    public final String toString() {
        return Rh.C.s(new StringBuilder("OpaqueKey(key="), this.f45785a, ')');
    }
}
