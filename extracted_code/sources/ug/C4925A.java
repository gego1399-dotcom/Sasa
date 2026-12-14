package ug;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ug.A, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4925A {

    /* renamed from: a, reason: collision with root package name */
    public final C4950w f55501a;

    public C4925A(C4950w c4950w) {
        this.f55501a = c4950w;
    }

    public final List a() {
        return kotlin.collections.o.h(this.f55501a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C4925A.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return r0.r.f(this.f55501a, ((C4925A) obj).f55501a);
    }

    public final int hashCode() {
        return r0.r.g(this.f55501a) + (C4925A.class.hashCode() * 31);
    }

    public final String toString() {
        return "PeripheralPlatformConfig(android=" + this.f55501a + ')';
    }
}
