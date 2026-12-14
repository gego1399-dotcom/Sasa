package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class J0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f23809a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f23810b;

    /* renamed from: c, reason: collision with root package name */
    public final double f23811c;

    /* renamed from: d, reason: collision with root package name */
    public final long f23812d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f23813e;

    /* renamed from: f, reason: collision with root package name */
    public final long f23814f;

    public J0(String str, boolean z5, double d7, long j10, boolean z6, long j11) {
        this.f23809a = str;
        this.f23810b = z5;
        this.f23811c = d7;
        this.f23812d = j10;
        this.f23813e = z6;
        this.f23814f = j11;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23809a, Boolean.valueOf(this.f23810b), Double.valueOf(this.f23811c), Long.valueOf(this.f23812d), Boolean.valueOf(this.f23813e), Long.valueOf(this.f23814f));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), J0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        J0 j02 = (J0) obj;
        return android.support.v4.media.session.a.n(this.f23809a, j02.f23809a) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f23810b), Boolean.valueOf(j02.f23810b)) && android.support.v4.media.session.a.n(Double.valueOf(this.f23811c), Double.valueOf(j02.f23811c)) && android.support.v4.media.session.a.n(Long.valueOf(this.f23812d), Long.valueOf(j02.f23812d)) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f23813e), Boolean.valueOf(j02.f23813e)) && android.support.v4.media.session.a.n(Long.valueOf(this.f23814f), Long.valueOf(j02.f23814f));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Long.valueOf(this.f23814f)) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f23813e)) + ((android.support.v4.media.session.a.p(Long.valueOf(this.f23812d)) + Re.j.i(this.f23811c, (android.support.v4.media.session.a.p(Boolean.valueOf(this.f23810b)) + ((android.support.v4.media.session.a.p(this.f23809a) + (J0.class.hashCode() * 31)) * 31)) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlatformTileOverlay(tileOverlayId=");
        sb2.append(this.f23809a);
        sb2.append(", fadeIn=");
        sb2.append(this.f23810b);
        sb2.append(", transparency=");
        sb2.append(this.f23811c);
        A.B.y(sb2, ", zIndex=", this.f23812d, ", visible=");
        sb2.append(this.f23813e);
        sb2.append(", tileSize=");
        sb2.append(this.f23814f);
        sb2.append(")");
        return sb2.toString();
    }
}
