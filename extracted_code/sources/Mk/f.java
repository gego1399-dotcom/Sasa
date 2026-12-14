package Mk;

import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final C5431b f10366a;

    /* renamed from: b, reason: collision with root package name */
    public final C0604d f10367b;

    public f(C5431b classId, C0604d c0604d) {
        Intrinsics.d(classId, "classId");
        this.f10366a = classId;
        this.f10367b = c0604d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return Intrinsics.areEqual(this.f10366a, ((f) obj).f10366a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10366a.hashCode();
    }
}
