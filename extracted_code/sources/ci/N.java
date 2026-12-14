package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public final String f23828a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC1650t0 f23829b;

    /* renamed from: c, reason: collision with root package name */
    public final double f23830c;

    /* renamed from: d, reason: collision with root package name */
    public final Double f23831d;

    /* renamed from: e, reason: collision with root package name */
    public final Double f23832e;

    public N(String str, EnumC1650t0 enumC1650t0, double d7, Double d8, Double d10) {
        this.f23828a = str;
        this.f23829b = enumC1650t0;
        this.f23830c = d7;
        this.f23831d = d8;
        this.f23832e = d10;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23828a, this.f23829b, Double.valueOf(this.f23830c), this.f23831d, this.f23832e);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), N.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        N n = (N) obj;
        return android.support.v4.media.session.a.n(this.f23828a, n.f23828a) && android.support.v4.media.session.a.n(this.f23829b, n.f23829b) && android.support.v4.media.session.a.n(Double.valueOf(this.f23830c), Double.valueOf(n.f23830c)) && android.support.v4.media.session.a.n(this.f23831d, n.f23831d) && android.support.v4.media.session.a.n(this.f23832e, n.f23832e);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23832e) + ((android.support.v4.media.session.a.p(this.f23831d) + Re.j.i(this.f23830c, (android.support.v4.media.session.a.p(this.f23829b) + ((android.support.v4.media.session.a.p(this.f23828a) + (N.class.hashCode() * 31)) * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        return "PlatformBitmapAssetMap(assetName=" + this.f23828a + ", bitmapScaling=" + this.f23829b + ", imagePixelRatio=" + this.f23830c + ", width=" + this.f23831d + ", height=" + this.f23832e + ")";
    }
}
