package ci;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f23838a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC1650t0 f23839b;

    /* renamed from: c, reason: collision with root package name */
    public final double f23840c;

    /* renamed from: d, reason: collision with root package name */
    public final Double f23841d;

    /* renamed from: e, reason: collision with root package name */
    public final Double f23842e;

    public P(byte[] bArr, EnumC1650t0 enumC1650t0, double d7, Double d8, Double d10) {
        this.f23838a = bArr;
        this.f23839b = enumC1650t0;
        this.f23840c = d7;
        this.f23841d = d8;
        this.f23842e = d10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List a() {
        return CollectionsKt.listOf(this.f23838a, this.f23839b, Double.valueOf(this.f23840c), this.f23841d, this.f23842e);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), P.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        P p10 = (P) obj;
        return android.support.v4.media.session.a.n(this.f23838a, p10.f23838a) && android.support.v4.media.session.a.n(this.f23839b, p10.f23839b) && android.support.v4.media.session.a.n(Double.valueOf(this.f23840c), Double.valueOf(p10.f23840c)) && android.support.v4.media.session.a.n(this.f23841d, p10.f23841d) && android.support.v4.media.session.a.n(this.f23842e, p10.f23842e);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23842e) + ((android.support.v4.media.session.a.p(this.f23841d) + Re.j.i(this.f23840c, (android.support.v4.media.session.a.p(this.f23839b) + ((android.support.v4.media.session.a.p(this.f23838a) + (P.class.hashCode() * 31)) * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        return "PlatformBitmapBytesMap(byteData=" + Arrays.toString(this.f23838a) + ", bitmapScaling=" + this.f23839b + ", imagePixelRatio=" + this.f23840c + ", width=" + this.f23841d + ", height=" + this.f23842e + ")";
    }
}
