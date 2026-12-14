package ug;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public final String f55562a;

    public P(String str) {
        this.f55562a = str;
    }

    public final List a() {
        return kotlin.collections.o.h(this.f55562a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), P.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return r0.r.f(this.f55562a, ((P) obj).f55562a);
    }

    public final int hashCode() {
        return r0.r.g(this.f55562a) + (P.class.hashCode() * 31);
    }

    public final String toString() {
        return Rh.C.s(new StringBuilder("UniversalBleDescriptor(uuid="), this.f55562a, ')');
    }
}
