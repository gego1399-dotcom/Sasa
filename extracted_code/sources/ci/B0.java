package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class B0 {

    /* renamed from: a, reason: collision with root package name */
    public final C0 f23744a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f23745b;

    public B0(C0 c0, Double d7) {
        this.f23744a = c0;
        this.f23745b = d7;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23744a, this.f23745b);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), B0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        B0 b0 = (B0) obj;
        return android.support.v4.media.session.a.n(this.f23744a, b0.f23744a) && android.support.v4.media.session.a.n(this.f23745b, b0.f23745b);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23745b) + ((android.support.v4.media.session.a.p(this.f23744a) + (B0.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformPatternItem(type=" + this.f23744a + ", length=" + this.f23745b + ")";
    }
}
