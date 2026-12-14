package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class E0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f23756a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f23757b;

    /* renamed from: c, reason: collision with root package name */
    public final C1631j0 f23758c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f23759d;

    /* renamed from: e, reason: collision with root package name */
    public final List f23760e;

    /* renamed from: f, reason: collision with root package name */
    public final List f23761f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f23762g;

    /* renamed from: h, reason: collision with root package name */
    public final C1631j0 f23763h;

    /* renamed from: i, reason: collision with root package name */
    public final long f23764i;

    /* renamed from: j, reason: collision with root package name */
    public final long f23765j;

    public E0(String str, boolean z5, C1631j0 c1631j0, boolean z6, List list, List list2, boolean z10, C1631j0 c1631j02, long j10, long j11) {
        this.f23756a = str;
        this.f23757b = z5;
        this.f23758c = c1631j0;
        this.f23759d = z6;
        this.f23760e = list;
        this.f23761f = list2;
        this.f23762g = z10;
        this.f23763h = c1631j02;
        this.f23764i = j10;
        this.f23765j = j11;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23756a, Boolean.valueOf(this.f23757b), this.f23758c, Boolean.valueOf(this.f23759d), this.f23760e, this.f23761f, Boolean.valueOf(this.f23762g), this.f23763h, Long.valueOf(this.f23764i), Long.valueOf(this.f23765j));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), E0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        E0 e02 = (E0) obj;
        return android.support.v4.media.session.a.n(this.f23756a, e02.f23756a) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f23757b), Boolean.valueOf(e02.f23757b)) && android.support.v4.media.session.a.n(this.f23758c, e02.f23758c) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f23759d), Boolean.valueOf(e02.f23759d)) && android.support.v4.media.session.a.n(this.f23760e, e02.f23760e) && android.support.v4.media.session.a.n(this.f23761f, e02.f23761f) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f23762g), Boolean.valueOf(e02.f23762g)) && android.support.v4.media.session.a.n(this.f23763h, e02.f23763h) && android.support.v4.media.session.a.n(Long.valueOf(this.f23764i), Long.valueOf(e02.f23764i)) && android.support.v4.media.session.a.n(Long.valueOf(this.f23765j), Long.valueOf(e02.f23765j));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Long.valueOf(this.f23765j)) + ((android.support.v4.media.session.a.p(Long.valueOf(this.f23764i)) + ((android.support.v4.media.session.a.p(this.f23763h) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f23762g)) + ((android.support.v4.media.session.a.p(this.f23761f) + ((android.support.v4.media.session.a.p(this.f23760e) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f23759d)) + ((android.support.v4.media.session.a.p(this.f23758c) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f23757b)) + ((android.support.v4.media.session.a.p(this.f23756a) + (E0.class.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PlatformPolygon(polygonId=" + this.f23756a + ", consumesTapEvents=" + this.f23757b + ", fillColor=" + this.f23758c + ", geodesic=" + this.f23759d + ", points=" + this.f23760e + ", holes=" + this.f23761f + ", visible=" + this.f23762g + ", strokeColor=" + this.f23763h + ", strokeWidth=" + this.f23764i + ", zIndex=" + this.f23765j + ")";
    }
}
