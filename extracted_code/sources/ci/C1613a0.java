package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.a0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1613a0 {

    /* renamed from: a, reason: collision with root package name */
    public final double f23886a;

    /* renamed from: b, reason: collision with root package name */
    public final double f23887b;

    public C1613a0(double d7, double d8) {
        this.f23886a = d7;
        this.f23887b = d8;
    }

    public final List a() {
        return CollectionsKt.listOf(Double.valueOf(this.f23886a), Double.valueOf(this.f23887b));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1613a0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1613a0 c1613a0 = (C1613a0) obj;
        return android.support.v4.media.session.a.n(Double.valueOf(this.f23886a), Double.valueOf(c1613a0.f23886a)) && android.support.v4.media.session.a.n(Double.valueOf(this.f23887b), Double.valueOf(c1613a0.f23887b));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Double.valueOf(this.f23887b)) + Re.j.i(this.f23886a, C1613a0.class.hashCode() * 31, 31);
    }

    public final String toString() {
        return "PlatformCameraUpdateScrollBy(dx=" + this.f23886a + ", dy=" + this.f23887b + ")";
    }
}
