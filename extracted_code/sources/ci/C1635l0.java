package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.l0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1635l0 {

    /* renamed from: a, reason: collision with root package name */
    public final double f23975a;

    /* renamed from: b, reason: collision with root package name */
    public final double f23976b;

    /* renamed from: c, reason: collision with root package name */
    public final double f23977c;

    /* renamed from: d, reason: collision with root package name */
    public final double f23978d;

    public C1635l0(double d7, double d8, double d10, double d11) {
        this.f23975a = d7;
        this.f23976b = d8;
        this.f23977c = d10;
        this.f23978d = d11;
    }

    public final List a() {
        return CollectionsKt.listOf(Double.valueOf(this.f23975a), Double.valueOf(this.f23976b), Double.valueOf(this.f23977c), Double.valueOf(this.f23978d));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1635l0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1635l0 c1635l0 = (C1635l0) obj;
        return android.support.v4.media.session.a.n(Double.valueOf(this.f23975a), Double.valueOf(c1635l0.f23975a)) && android.support.v4.media.session.a.n(Double.valueOf(this.f23976b), Double.valueOf(c1635l0.f23976b)) && android.support.v4.media.session.a.n(Double.valueOf(this.f23977c), Double.valueOf(c1635l0.f23977c)) && android.support.v4.media.session.a.n(Double.valueOf(this.f23978d), Double.valueOf(c1635l0.f23978d));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Double.valueOf(this.f23978d)) + Re.j.i(this.f23977c, Re.j.i(this.f23976b, Re.j.i(this.f23975a, C1635l0.class.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "PlatformEdgeInsets(top=" + this.f23975a + ", bottom=" + this.f23976b + ", left=" + this.f23977c + ", right=" + this.f23978d + ")";
    }
}
