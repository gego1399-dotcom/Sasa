package k5;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public static final f f50531c;

    /* renamed from: a, reason: collision with root package name */
    public final Zl.b f50532a;

    /* renamed from: b, reason: collision with root package name */
    public final Zl.b f50533b;

    static {
        b bVar = b.f50528a;
        f50531c = new f(bVar, bVar);
    }

    public f(Zl.b bVar, Zl.b bVar2) {
        this.f50532a = bVar;
        this.f50533b = bVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f50532a, fVar.f50532a) && Intrinsics.areEqual(this.f50533b, fVar.f50533b);
    }

    public final int hashCode() {
        return this.f50533b.hashCode() + (this.f50532a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.f50532a + ", height=" + this.f50533b + ')';
    }
}
