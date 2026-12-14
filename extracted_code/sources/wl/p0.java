package wl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* loaded from: classes.dex */
public final class p0 implements SerialDescriptor {

    /* renamed from: a, reason: collision with root package name */
    public final String f57237a;

    /* renamed from: b, reason: collision with root package name */
    public final ul.g f57238b;

    public p0(String str, ul.g kind) {
        Intrinsics.d(kind, "kind");
        this.f57237a = str;
        this.f57238b = kind;
    }

    public final void a() {
        throw new IllegalStateException(A.B.q(new StringBuilder("Primitive descriptor "), this.f57237a, " does not have elements"));
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String name) {
        Intrinsics.d(name, "name");
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int d() {
        return 0;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String e(int i10) {
        a();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return Intrinsics.areEqual(this.f57237a, p0Var.f57237a) && Intrinsics.areEqual(this.f57238b, p0Var.f57238b);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List f(int i10) {
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor g(int i10) {
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String h() {
        return this.f57237a;
    }

    public final int hashCode() {
        return (this.f57238b.hashCode() * 31) + this.f57237a.hashCode();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i(int i10) {
        a();
        throw null;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final P4.y l() {
        return this.f57238b;
    }

    public final String toString() {
        return Rh.C.s(new StringBuilder("PrimitiveDescriptor("), this.f57237a, ')');
    }
}
