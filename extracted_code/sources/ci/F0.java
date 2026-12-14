package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class F0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f23767a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f23768b;

    /* renamed from: c, reason: collision with root package name */
    public final C1631j0 f23769c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f23770d;

    /* renamed from: e, reason: collision with root package name */
    public final EnumC1645q0 f23771e;

    /* renamed from: f, reason: collision with root package name */
    public final List f23772f;

    /* renamed from: g, reason: collision with root package name */
    public final List f23773g;

    /* renamed from: h, reason: collision with root package name */
    public final C1621e0 f23774h;

    /* renamed from: i, reason: collision with root package name */
    public final C1621e0 f23775i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f23776j;

    /* renamed from: k, reason: collision with root package name */
    public final long f23777k;

    /* renamed from: l, reason: collision with root package name */
    public final long f23778l;

    public F0(String str, boolean z5, C1631j0 c1631j0, boolean z6, EnumC1645q0 enumC1645q0, List list, List list2, C1621e0 c1621e0, C1621e0 c1621e02, boolean z10, long j10, long j11) {
        this.f23767a = str;
        this.f23768b = z5;
        this.f23769c = c1631j0;
        this.f23770d = z6;
        this.f23771e = enumC1645q0;
        this.f23772f = list;
        this.f23773g = list2;
        this.f23774h = c1621e0;
        this.f23775i = c1621e02;
        this.f23776j = z10;
        this.f23777k = j10;
        this.f23778l = j11;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23767a, Boolean.valueOf(this.f23768b), this.f23769c, Boolean.valueOf(this.f23770d), this.f23771e, this.f23772f, this.f23773g, this.f23774h, this.f23775i, Boolean.valueOf(this.f23776j), Long.valueOf(this.f23777k), Long.valueOf(this.f23778l));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), F0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        F0 f02 = (F0) obj;
        return android.support.v4.media.session.a.n(this.f23767a, f02.f23767a) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f23768b), Boolean.valueOf(f02.f23768b)) && android.support.v4.media.session.a.n(this.f23769c, f02.f23769c) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f23770d), Boolean.valueOf(f02.f23770d)) && android.support.v4.media.session.a.n(this.f23771e, f02.f23771e) && android.support.v4.media.session.a.n(this.f23772f, f02.f23772f) && android.support.v4.media.session.a.n(this.f23773g, f02.f23773g) && android.support.v4.media.session.a.n(this.f23774h, f02.f23774h) && android.support.v4.media.session.a.n(this.f23775i, f02.f23775i) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f23776j), Boolean.valueOf(f02.f23776j)) && android.support.v4.media.session.a.n(Long.valueOf(this.f23777k), Long.valueOf(f02.f23777k)) && android.support.v4.media.session.a.n(Long.valueOf(this.f23778l), Long.valueOf(f02.f23778l));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Long.valueOf(this.f23778l)) + ((android.support.v4.media.session.a.p(Long.valueOf(this.f23777k)) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f23776j)) + ((android.support.v4.media.session.a.p(this.f23775i) + ((android.support.v4.media.session.a.p(this.f23774h) + ((android.support.v4.media.session.a.p(this.f23773g) + ((android.support.v4.media.session.a.p(this.f23772f) + ((android.support.v4.media.session.a.p(this.f23771e) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f23770d)) + ((android.support.v4.media.session.a.p(this.f23769c) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f23768b)) + ((android.support.v4.media.session.a.p(this.f23767a) + (F0.class.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PlatformPolyline(polylineId=" + this.f23767a + ", consumesTapEvents=" + this.f23768b + ", color=" + this.f23769c + ", geodesic=" + this.f23770d + ", jointType=" + this.f23771e + ", patterns=" + this.f23772f + ", points=" + this.f23773g + ", startCap=" + this.f23774h + ", endCap=" + this.f23775i + ", visible=" + this.f23776j + ", width=" + this.f23777k + ", zIndex=" + this.f23778l + ")";
    }
}
