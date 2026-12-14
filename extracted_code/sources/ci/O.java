package ci;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f23833a;

    /* renamed from: b, reason: collision with root package name */
    public final C1633k0 f23834b;

    public O(byte[] bArr, C1633k0 c1633k0) {
        this.f23833a = bArr;
        this.f23834b = c1633k0;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23833a, this.f23834b);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), O.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        O o3 = (O) obj;
        return android.support.v4.media.session.a.n(this.f23833a, o3.f23833a) && android.support.v4.media.session.a.n(this.f23834b, o3.f23834b);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23834b) + ((android.support.v4.media.session.a.p(this.f23833a) + (O.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformBitmapBytes(byteData=" + Arrays.toString(this.f23833a) + ", size=" + this.f23834b + ")";
    }
}
