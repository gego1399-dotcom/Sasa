package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final double f24067a;

    /* renamed from: b, reason: collision with root package name */
    public final C1633k0 f24068b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f24069c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f24070d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f24071e;

    /* renamed from: f, reason: collision with root package name */
    public final K f24072f;

    /* renamed from: g, reason: collision with root package name */
    public final C1643p0 f24073g;

    /* renamed from: h, reason: collision with root package name */
    public final C1646r0 f24074h;

    /* renamed from: i, reason: collision with root package name */
    public final double f24075i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f24076j;

    /* renamed from: k, reason: collision with root package name */
    public final double f24077k;

    /* renamed from: l, reason: collision with root package name */
    public final String f24078l;
    public final String m;
    public final z0 n;

    public x0(double d7, C1633k0 c1633k0, boolean z5, boolean z6, boolean z10, K k10, C1643p0 c1643p0, C1646r0 c1646r0, double d8, boolean z11, double d10, String str, String str2, z0 z0Var) {
        this.f24067a = d7;
        this.f24068b = c1633k0;
        this.f24069c = z5;
        this.f24070d = z6;
        this.f24071e = z10;
        this.f24072f = k10;
        this.f24073g = c1643p0;
        this.f24074h = c1646r0;
        this.f24075i = d8;
        this.f24076j = z11;
        this.f24077k = d10;
        this.f24078l = str;
        this.m = str2;
        this.n = z0Var;
    }

    public final List a() {
        return CollectionsKt.listOf(Double.valueOf(this.f24067a), this.f24068b, Boolean.valueOf(this.f24069c), Boolean.valueOf(this.f24070d), Boolean.valueOf(this.f24071e), this.f24072f, this.f24073g, this.f24074h, Double.valueOf(this.f24075i), Boolean.valueOf(this.f24076j), Double.valueOf(this.f24077k), this.f24078l, this.m, this.n);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), x0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        x0 x0Var = (x0) obj;
        return android.support.v4.media.session.a.n(Double.valueOf(this.f24067a), Double.valueOf(x0Var.f24067a)) && android.support.v4.media.session.a.n(this.f24068b, x0Var.f24068b) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f24069c), Boolean.valueOf(x0Var.f24069c)) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f24070d), Boolean.valueOf(x0Var.f24070d)) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f24071e), Boolean.valueOf(x0Var.f24071e)) && android.support.v4.media.session.a.n(this.f24072f, x0Var.f24072f) && android.support.v4.media.session.a.n(this.f24073g, x0Var.f24073g) && android.support.v4.media.session.a.n(this.f24074h, x0Var.f24074h) && android.support.v4.media.session.a.n(Double.valueOf(this.f24075i), Double.valueOf(x0Var.f24075i)) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f24076j), Boolean.valueOf(x0Var.f24076j)) && android.support.v4.media.session.a.n(Double.valueOf(this.f24077k), Double.valueOf(x0Var.f24077k)) && android.support.v4.media.session.a.n(this.f24078l, x0Var.f24078l) && android.support.v4.media.session.a.n(this.m, x0Var.m) && android.support.v4.media.session.a.n(this.n, x0Var.n);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.n) + ((android.support.v4.media.session.a.p(this.m) + ((android.support.v4.media.session.a.p(this.f24078l) + Re.j.i(this.f24077k, (android.support.v4.media.session.a.p(Boolean.valueOf(this.f24076j)) + Re.j.i(this.f24075i, (android.support.v4.media.session.a.p(this.f24074h) + ((android.support.v4.media.session.a.p(this.f24073g) + ((android.support.v4.media.session.a.p(this.f24072f) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f24071e)) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f24070d)) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f24069c)) + ((android.support.v4.media.session.a.p(this.f24068b) + Re.j.i(this.f24067a, x0.class.hashCode() * 31, 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31)) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlatformMarker(alpha=");
        sb2.append(this.f24067a);
        sb2.append(", anchor=");
        sb2.append(this.f24068b);
        sb2.append(", consumeTapEvents=");
        sb2.append(this.f24069c);
        sb2.append(", draggable=");
        sb2.append(this.f24070d);
        sb2.append(", flat=");
        sb2.append(this.f24071e);
        sb2.append(", icon=");
        sb2.append(this.f24072f);
        sb2.append(", infoWindow=");
        sb2.append(this.f24073g);
        sb2.append(", position=");
        sb2.append(this.f24074h);
        sb2.append(", rotation=");
        sb2.append(this.f24075i);
        sb2.append(", visible=");
        sb2.append(this.f24076j);
        sb2.append(", zIndex=");
        sb2.append(this.f24077k);
        A.B.z(sb2, ", markerId=", this.f24078l, ", clusterManagerId=", this.m);
        sb2.append(", collisionBehavior=");
        sb2.append(this.n);
        sb2.append(")");
        return sb2.toString();
    }
}
