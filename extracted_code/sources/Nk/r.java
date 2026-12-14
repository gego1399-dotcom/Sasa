package nk;

import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final C5435f f53274a;

    /* renamed from: b, reason: collision with root package name */
    public final gk.r f53275b;

    public r(C5435f name, gk.r rVar) {
        Intrinsics.d(name, "name");
        this.f53274a = name;
        this.f53275b = rVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return Intrinsics.areEqual(this.f53274a, ((r) obj).f53274a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f53274a.hashCode();
    }
}
