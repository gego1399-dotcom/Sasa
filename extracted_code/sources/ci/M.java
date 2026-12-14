package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public final String f23822a;

    /* renamed from: b, reason: collision with root package name */
    public final double f23823b;

    /* renamed from: c, reason: collision with root package name */
    public final C1633k0 f23824c;

    public M(String str, double d7, C1633k0 c1633k0) {
        this.f23822a = str;
        this.f23823b = d7;
        this.f23824c = c1633k0;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23822a, Double.valueOf(this.f23823b), this.f23824c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), M.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        M m = (M) obj;
        return android.support.v4.media.session.a.n(this.f23822a, m.f23822a) && android.support.v4.media.session.a.n(Double.valueOf(this.f23823b), Double.valueOf(m.f23823b)) && android.support.v4.media.session.a.n(this.f23824c, m.f23824c);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23824c) + Re.j.i(this.f23823b, (android.support.v4.media.session.a.p(this.f23822a) + (M.class.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "PlatformBitmapAssetImage(name=" + this.f23822a + ", scale=" + this.f23823b + ", size=" + this.f23824c + ")";
    }
}
