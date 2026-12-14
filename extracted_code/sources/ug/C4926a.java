package ug;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ug.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4926a {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f55611a;

    public C4926a(Boolean bool) {
        this.f55611a = bool;
    }

    public final Boolean a() {
        return this.f55611a;
    }

    public final List b() {
        return kotlin.collections.o.h(this.f55611a);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C4926a.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return r0.r.f(this.f55611a, ((C4926a) obj).f55611a);
    }

    public final int hashCode() {
        return r0.r.g(this.f55611a) + (C4926a.class.hashCode() * 31);
    }

    public final String toString() {
        return "AndroidConnectionOptions(closeGattOnDetach=" + this.f55611a + ')';
    }
}
