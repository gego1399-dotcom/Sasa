package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.u0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1652u0 {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f24031a;

    /* renamed from: b, reason: collision with root package name */
    public final U f24032b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC1654v0 f24033c;

    /* renamed from: d, reason: collision with root package name */
    public final L0 f24034d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f24035e;

    /* renamed from: f, reason: collision with root package name */
    public final Boolean f24036f;

    /* renamed from: g, reason: collision with root package name */
    public final Boolean f24037g;

    /* renamed from: h, reason: collision with root package name */
    public final Boolean f24038h;

    /* renamed from: i, reason: collision with root package name */
    public final Boolean f24039i;

    /* renamed from: j, reason: collision with root package name */
    public final Boolean f24040j;

    /* renamed from: k, reason: collision with root package name */
    public final Boolean f24041k;

    /* renamed from: l, reason: collision with root package name */
    public final Boolean f24042l;
    public final Boolean m;
    public final C1635l0 n;

    /* renamed from: o, reason: collision with root package name */
    public final Boolean f24043o;

    /* renamed from: p, reason: collision with root package name */
    public final Boolean f24044p;

    /* renamed from: q, reason: collision with root package name */
    public final Boolean f24045q;

    /* renamed from: r, reason: collision with root package name */
    public final Boolean f24046r;

    /* renamed from: s, reason: collision with root package name */
    public final A0 f24047s;

    /* renamed from: t, reason: collision with root package name */
    public final String f24048t;
    public final String u;

    public C1652u0(Boolean bool, U u, EnumC1654v0 enumC1654v0, L0 l02, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, C1635l0 c1635l0, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14, A0 a02, String str, String str2) {
        this.f24031a = bool;
        this.f24032b = u;
        this.f24033c = enumC1654v0;
        this.f24034d = l02;
        this.f24035e = bool2;
        this.f24036f = bool3;
        this.f24037g = bool4;
        this.f24038h = bool5;
        this.f24039i = bool6;
        this.f24040j = bool7;
        this.f24041k = bool8;
        this.f24042l = bool9;
        this.m = bool10;
        this.n = c1635l0;
        this.f24043o = bool11;
        this.f24044p = bool12;
        this.f24045q = bool13;
        this.f24046r = bool14;
        this.f24047s = a02;
        this.f24048t = str;
        this.u = str2;
    }

    public final String a() {
        return this.f24048t;
    }

    public final A0 b() {
        return this.f24047s;
    }

    public final List c() {
        return CollectionsKt.listOf(this.f24031a, this.f24032b, this.f24033c, this.f24034d, this.f24035e, this.f24036f, this.f24037g, this.f24038h, this.f24039i, this.f24040j, this.f24041k, this.f24042l, this.m, this.n, this.f24043o, this.f24044p, this.f24045q, this.f24046r, this.f24047s, this.f24048t, this.u);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1652u0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1652u0 c1652u0 = (C1652u0) obj;
        return android.support.v4.media.session.a.n(this.f24031a, c1652u0.f24031a) && android.support.v4.media.session.a.n(this.f24032b, c1652u0.f24032b) && android.support.v4.media.session.a.n(this.f24033c, c1652u0.f24033c) && android.support.v4.media.session.a.n(this.f24034d, c1652u0.f24034d) && android.support.v4.media.session.a.n(this.f24035e, c1652u0.f24035e) && android.support.v4.media.session.a.n(this.f24036f, c1652u0.f24036f) && android.support.v4.media.session.a.n(this.f24037g, c1652u0.f24037g) && android.support.v4.media.session.a.n(this.f24038h, c1652u0.f24038h) && android.support.v4.media.session.a.n(this.f24039i, c1652u0.f24039i) && android.support.v4.media.session.a.n(this.f24040j, c1652u0.f24040j) && android.support.v4.media.session.a.n(this.f24041k, c1652u0.f24041k) && android.support.v4.media.session.a.n(this.f24042l, c1652u0.f24042l) && android.support.v4.media.session.a.n(this.m, c1652u0.m) && android.support.v4.media.session.a.n(this.n, c1652u0.n) && android.support.v4.media.session.a.n(this.f24043o, c1652u0.f24043o) && android.support.v4.media.session.a.n(this.f24044p, c1652u0.f24044p) && android.support.v4.media.session.a.n(this.f24045q, c1652u0.f24045q) && android.support.v4.media.session.a.n(this.f24046r, c1652u0.f24046r) && android.support.v4.media.session.a.n(this.f24047s, c1652u0.f24047s) && android.support.v4.media.session.a.n(this.f24048t, c1652u0.f24048t) && android.support.v4.media.session.a.n(this.u, c1652u0.u);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.u) + ((android.support.v4.media.session.a.p(this.f24048t) + ((android.support.v4.media.session.a.p(this.f24047s) + ((android.support.v4.media.session.a.p(this.f24046r) + ((android.support.v4.media.session.a.p(this.f24045q) + ((android.support.v4.media.session.a.p(this.f24044p) + ((android.support.v4.media.session.a.p(this.f24043o) + ((android.support.v4.media.session.a.p(this.n) + ((android.support.v4.media.session.a.p(this.m) + ((android.support.v4.media.session.a.p(this.f24042l) + ((android.support.v4.media.session.a.p(this.f24041k) + ((android.support.v4.media.session.a.p(this.f24040j) + ((android.support.v4.media.session.a.p(this.f24039i) + ((android.support.v4.media.session.a.p(this.f24038h) + ((android.support.v4.media.session.a.p(this.f24037g) + ((android.support.v4.media.session.a.p(this.f24036f) + ((android.support.v4.media.session.a.p(this.f24035e) + ((android.support.v4.media.session.a.p(this.f24034d) + ((android.support.v4.media.session.a.p(this.f24033c) + ((android.support.v4.media.session.a.p(this.f24032b) + ((android.support.v4.media.session.a.p(this.f24031a) + (C1652u0.class.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlatformMapConfiguration(compassEnabled=");
        sb2.append(this.f24031a);
        sb2.append(", cameraTargetBounds=");
        sb2.append(this.f24032b);
        sb2.append(", mapType=");
        sb2.append(this.f24033c);
        sb2.append(", minMaxZoomPreference=");
        sb2.append(this.f24034d);
        sb2.append(", mapToolbarEnabled=");
        sb2.append(this.f24035e);
        sb2.append(", rotateGesturesEnabled=");
        sb2.append(this.f24036f);
        sb2.append(", scrollGesturesEnabled=");
        sb2.append(this.f24037g);
        sb2.append(", tiltGesturesEnabled=");
        sb2.append(this.f24038h);
        sb2.append(", trackCameraPosition=");
        sb2.append(this.f24039i);
        sb2.append(", zoomControlsEnabled=");
        sb2.append(this.f24040j);
        sb2.append(", zoomGesturesEnabled=");
        sb2.append(this.f24041k);
        sb2.append(", myLocationEnabled=");
        sb2.append(this.f24042l);
        sb2.append(", myLocationButtonEnabled=");
        sb2.append(this.m);
        sb2.append(", padding=");
        sb2.append(this.n);
        sb2.append(", indoorViewEnabled=");
        sb2.append(this.f24043o);
        sb2.append(", trafficEnabled=");
        sb2.append(this.f24044p);
        sb2.append(", buildingsEnabled=");
        sb2.append(this.f24045q);
        sb2.append(", liteModeEnabled=");
        sb2.append(this.f24046r);
        sb2.append(", markerType=");
        sb2.append(this.f24047s);
        sb2.append(", mapId=");
        sb2.append(this.f24048t);
        sb2.append(", style=");
        return A.B.q(sb2, this.u, ")");
    }
}
