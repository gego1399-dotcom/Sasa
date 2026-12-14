package ci;

import A.AbstractC0032a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.b0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1615b0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f23891a;

    public C1615b0(boolean z5) {
        this.f23891a = z5;
    }

    public final List a() {
        return kotlin.collections.o.h(Boolean.valueOf(this.f23891a));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1615b0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return android.support.v4.media.session.a.n(Boolean.valueOf(this.f23891a), Boolean.valueOf(((C1615b0) obj).f23891a));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Boolean.valueOf(this.f23891a)) + (C1615b0.class.hashCode() * 31);
    }

    public final String toString() {
        return AbstractC0032a.f("PlatformCameraUpdateZoom(out=", ")", this.f23891a);
    }
}
