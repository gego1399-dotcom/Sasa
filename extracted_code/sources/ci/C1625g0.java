package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.g0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1625g0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f23915a;

    /* renamed from: b, reason: collision with root package name */
    public final C1631j0 f23916b;

    /* renamed from: c, reason: collision with root package name */
    public final C1631j0 f23917c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f23918d;

    /* renamed from: e, reason: collision with root package name */
    public final long f23919e;

    /* renamed from: f, reason: collision with root package name */
    public final double f23920f;

    /* renamed from: g, reason: collision with root package name */
    public final C1646r0 f23921g;

    /* renamed from: h, reason: collision with root package name */
    public final double f23922h;

    /* renamed from: i, reason: collision with root package name */
    public final String f23923i;

    public C1625g0(boolean z5, C1631j0 c1631j0, C1631j0 c1631j02, boolean z6, long j10, double d7, C1646r0 c1646r0, double d8, String str) {
        this.f23915a = z5;
        this.f23916b = c1631j0;
        this.f23917c = c1631j02;
        this.f23918d = z6;
        this.f23919e = j10;
        this.f23920f = d7;
        this.f23921g = c1646r0;
        this.f23922h = d8;
        this.f23923i = str;
    }

    public final List a() {
        return CollectionsKt.listOf(Boolean.valueOf(this.f23915a), this.f23916b, this.f23917c, Boolean.valueOf(this.f23918d), Long.valueOf(this.f23919e), Double.valueOf(this.f23920f), this.f23921g, Double.valueOf(this.f23922h), this.f23923i);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1625g0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1625g0 c1625g0 = (C1625g0) obj;
        return android.support.v4.media.session.a.n(Boolean.valueOf(this.f23915a), Boolean.valueOf(c1625g0.f23915a)) && android.support.v4.media.session.a.n(this.f23916b, c1625g0.f23916b) && android.support.v4.media.session.a.n(this.f23917c, c1625g0.f23917c) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f23918d), Boolean.valueOf(c1625g0.f23918d)) && android.support.v4.media.session.a.n(Long.valueOf(this.f23919e), Long.valueOf(c1625g0.f23919e)) && android.support.v4.media.session.a.n(Double.valueOf(this.f23920f), Double.valueOf(c1625g0.f23920f)) && android.support.v4.media.session.a.n(this.f23921g, c1625g0.f23921g) && android.support.v4.media.session.a.n(Double.valueOf(this.f23922h), Double.valueOf(c1625g0.f23922h)) && android.support.v4.media.session.a.n(this.f23923i, c1625g0.f23923i);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23923i) + Re.j.i(this.f23922h, (android.support.v4.media.session.a.p(this.f23921g) + Re.j.i(this.f23920f, (android.support.v4.media.session.a.p(Long.valueOf(this.f23919e)) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f23918d)) + ((android.support.v4.media.session.a.p(this.f23917c) + ((android.support.v4.media.session.a.p(this.f23916b) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f23915a)) + (C1625g0.class.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlatformCircle(consumeTapEvents=");
        sb2.append(this.f23915a);
        sb2.append(", fillColor=");
        sb2.append(this.f23916b);
        sb2.append(", strokeColor=");
        sb2.append(this.f23917c);
        sb2.append(", visible=");
        sb2.append(this.f23918d);
        sb2.append(", strokeWidth=");
        sb2.append(this.f23919e);
        sb2.append(", zIndex=");
        sb2.append(this.f23920f);
        sb2.append(", center=");
        sb2.append(this.f23921g);
        sb2.append(", radius=");
        sb2.append(this.f23922h);
        return Rh.C.u(sb2, ", circleId=", this.f23923i, ")");
    }
}
