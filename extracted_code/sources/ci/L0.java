package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class L0 {

    /* renamed from: a, reason: collision with root package name */
    public final Double f23820a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f23821b;

    public L0(Double d7, Double d8) {
        this.f23820a = d7;
        this.f23821b = d8;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23820a, this.f23821b);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), L0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        L0 l02 = (L0) obj;
        return android.support.v4.media.session.a.n(this.f23820a, l02.f23820a) && android.support.v4.media.session.a.n(this.f23821b, l02.f23821b);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23821b) + ((android.support.v4.media.session.a.p(this.f23820a) + (L0.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformZoomRange(min=" + this.f23820a + ", max=" + this.f23821b + ")";
    }
}
