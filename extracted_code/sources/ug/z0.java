package ug;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final C4928b f55837a;

    public z0(C4928b c4928b) {
        this.f55837a = c4928b;
    }

    public final C4928b a() {
        return this.f55837a;
    }

    public final List b() {
        return kotlin.collections.o.h(this.f55837a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), z0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return r0.r.f(this.f55837a, ((z0) obj).f55837a);
    }

    public final int hashCode() {
        return r0.r.g(this.f55837a) + (z0.class.hashCode() * 31);
    }

    public final String toString() {
        return "UniversalScanConfig(android=" + this.f55837a + ')';
    }
}
