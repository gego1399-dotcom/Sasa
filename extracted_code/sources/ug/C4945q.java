package ug;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ug.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4945q {

    /* renamed from: a, reason: collision with root package name */
    public final C4935g f55743a;

    /* renamed from: b, reason: collision with root package name */
    public final C4926a f55744b;

    public C4945q(C4935g c4935g, C4926a c4926a) {
        this.f55743a = c4935g;
        this.f55744b = c4926a;
    }

    public final C4926a a() {
        return this.f55744b;
    }

    public final List b() {
        return CollectionsKt.listOf(this.f55743a, this.f55744b);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C4945q.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C4945q c4945q = (C4945q) obj;
        return r0.r.f(this.f55743a, c4945q.f55743a) && r0.r.f(this.f55744b, c4945q.f55744b);
    }

    public final int hashCode() {
        return r0.r.g(this.f55744b) + ((r0.r.g(this.f55743a) + (C4945q.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ConnectionPlatformConfig(apple=" + this.f55743a + ", android=" + this.f55744b + ')';
    }
}
