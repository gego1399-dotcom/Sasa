package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.m0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1637m0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f23982a;

    /* renamed from: b, reason: collision with root package name */
    public final K f23983b;

    /* renamed from: c, reason: collision with root package name */
    public final C1646r0 f23984c;

    /* renamed from: d, reason: collision with root package name */
    public final C1648s0 f23985d;

    /* renamed from: e, reason: collision with root package name */
    public final Double f23986e;

    /* renamed from: f, reason: collision with root package name */
    public final Double f23987f;

    /* renamed from: g, reason: collision with root package name */
    public final C1633k0 f23988g;

    /* renamed from: h, reason: collision with root package name */
    public final double f23989h;

    /* renamed from: i, reason: collision with root package name */
    public final double f23990i;

    /* renamed from: j, reason: collision with root package name */
    public final long f23991j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f23992k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f23993l;

    public C1637m0(String str, K k10, C1646r0 c1646r0, C1648s0 c1648s0, Double d7, Double d8, C1633k0 c1633k0, double d10, double d11, long j10, boolean z5, boolean z6) {
        this.f23982a = str;
        this.f23983b = k10;
        this.f23984c = c1646r0;
        this.f23985d = c1648s0;
        this.f23986e = d7;
        this.f23987f = d8;
        this.f23988g = c1633k0;
        this.f23989h = d10;
        this.f23990i = d11;
        this.f23991j = j10;
        this.f23992k = z5;
        this.f23993l = z6;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23982a, this.f23983b, this.f23984c, this.f23985d, this.f23986e, this.f23987f, this.f23988g, Double.valueOf(this.f23989h), Double.valueOf(this.f23990i), Long.valueOf(this.f23991j), Boolean.valueOf(this.f23992k), Boolean.valueOf(this.f23993l));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1637m0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1637m0 c1637m0 = (C1637m0) obj;
        return android.support.v4.media.session.a.n(this.f23982a, c1637m0.f23982a) && android.support.v4.media.session.a.n(this.f23983b, c1637m0.f23983b) && android.support.v4.media.session.a.n(this.f23984c, c1637m0.f23984c) && android.support.v4.media.session.a.n(this.f23985d, c1637m0.f23985d) && android.support.v4.media.session.a.n(this.f23986e, c1637m0.f23986e) && android.support.v4.media.session.a.n(this.f23987f, c1637m0.f23987f) && android.support.v4.media.session.a.n(this.f23988g, c1637m0.f23988g) && android.support.v4.media.session.a.n(Double.valueOf(this.f23989h), Double.valueOf(c1637m0.f23989h)) && android.support.v4.media.session.a.n(Double.valueOf(this.f23990i), Double.valueOf(c1637m0.f23990i)) && android.support.v4.media.session.a.n(Long.valueOf(this.f23991j), Long.valueOf(c1637m0.f23991j)) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f23992k), Boolean.valueOf(c1637m0.f23992k)) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f23993l), Boolean.valueOf(c1637m0.f23993l));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Boolean.valueOf(this.f23993l)) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f23992k)) + ((android.support.v4.media.session.a.p(Long.valueOf(this.f23991j)) + Re.j.i(this.f23990i, Re.j.i(this.f23989h, (android.support.v4.media.session.a.p(this.f23988g) + ((android.support.v4.media.session.a.p(this.f23987f) + ((android.support.v4.media.session.a.p(this.f23986e) + ((android.support.v4.media.session.a.p(this.f23985d) + ((android.support.v4.media.session.a.p(this.f23984c) + ((android.support.v4.media.session.a.p(this.f23983b) + ((android.support.v4.media.session.a.p(this.f23982a) + (C1637m0.class.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PlatformGroundOverlay(groundOverlayId=" + this.f23982a + ", image=" + this.f23983b + ", position=" + this.f23984c + ", bounds=" + this.f23985d + ", width=" + this.f23986e + ", height=" + this.f23987f + ", anchor=" + this.f23988g + ", transparency=" + this.f23989h + ", bearing=" + this.f23990i + ", zIndex=" + this.f23991j + ", visible=" + this.f23992k + ", clickable=" + this.f23993l + ")";
    }
}
