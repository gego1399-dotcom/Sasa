package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.n0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1639n0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f23994a;

    /* renamed from: b, reason: collision with root package name */
    public final List f23995b;

    /* renamed from: c, reason: collision with root package name */
    public final C1641o0 f23996c;

    /* renamed from: d, reason: collision with root package name */
    public final double f23997d;

    /* renamed from: e, reason: collision with root package name */
    public final long f23998e;

    /* renamed from: f, reason: collision with root package name */
    public final Double f23999f;

    public C1639n0(String str, List list, C1641o0 c1641o0, double d7, long j10, Double d8) {
        this.f23994a = str;
        this.f23995b = list;
        this.f23996c = c1641o0;
        this.f23997d = d7;
        this.f23998e = j10;
        this.f23999f = d8;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23994a, this.f23995b, this.f23996c, Double.valueOf(this.f23997d), Long.valueOf(this.f23998e), this.f23999f);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1639n0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1639n0 c1639n0 = (C1639n0) obj;
        return android.support.v4.media.session.a.n(this.f23994a, c1639n0.f23994a) && android.support.v4.media.session.a.n(this.f23995b, c1639n0.f23995b) && android.support.v4.media.session.a.n(this.f23996c, c1639n0.f23996c) && android.support.v4.media.session.a.n(Double.valueOf(this.f23997d), Double.valueOf(c1639n0.f23997d)) && android.support.v4.media.session.a.n(Long.valueOf(this.f23998e), Long.valueOf(c1639n0.f23998e)) && android.support.v4.media.session.a.n(this.f23999f, c1639n0.f23999f);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23999f) + ((android.support.v4.media.session.a.p(Long.valueOf(this.f23998e)) + Re.j.i(this.f23997d, (android.support.v4.media.session.a.p(this.f23996c) + ((android.support.v4.media.session.a.p(this.f23995b) + ((android.support.v4.media.session.a.p(this.f23994a) + (C1639n0.class.hashCode() * 31)) * 31)) * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlatformHeatmap(heatmapId=");
        sb2.append(this.f23994a);
        sb2.append(", data=");
        sb2.append(this.f23995b);
        sb2.append(", gradient=");
        sb2.append(this.f23996c);
        sb2.append(", opacity=");
        sb2.append(this.f23997d);
        A.B.y(sb2, ", radius=", this.f23998e, ", maxIntensity=");
        sb2.append(this.f23999f);
        sb2.append(")");
        return sb2.toString();
    }
}
