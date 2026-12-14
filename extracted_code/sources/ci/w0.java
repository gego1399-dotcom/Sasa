package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final T f24056a;

    /* renamed from: b, reason: collision with root package name */
    public final C1652u0 f24057b;

    /* renamed from: c, reason: collision with root package name */
    public final List f24058c;

    /* renamed from: d, reason: collision with root package name */
    public final List f24059d;

    /* renamed from: e, reason: collision with root package name */
    public final List f24060e;

    /* renamed from: f, reason: collision with root package name */
    public final List f24061f;

    /* renamed from: g, reason: collision with root package name */
    public final List f24062g;

    /* renamed from: h, reason: collision with root package name */
    public final List f24063h;

    /* renamed from: i, reason: collision with root package name */
    public final List f24064i;

    /* renamed from: j, reason: collision with root package name */
    public final List f24065j;

    public w0(T t9, C1652u0 c1652u0, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8) {
        this.f24056a = t9;
        this.f24057b = c1652u0;
        this.f24058c = list;
        this.f24059d = list2;
        this.f24060e = list3;
        this.f24061f = list4;
        this.f24062g = list5;
        this.f24063h = list6;
        this.f24064i = list7;
        this.f24065j = list8;
    }

    public final T a() {
        return this.f24056a;
    }

    public final List b() {
        return this.f24058c;
    }

    public final List c() {
        return this.f24064i;
    }

    public final List d() {
        return this.f24065j;
    }

    public final List e() {
        return this.f24062g;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), w0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        w0 w0Var = (w0) obj;
        return android.support.v4.media.session.a.n(this.f24056a, w0Var.f24056a) && android.support.v4.media.session.a.n(this.f24057b, w0Var.f24057b) && android.support.v4.media.session.a.n(this.f24058c, w0Var.f24058c) && android.support.v4.media.session.a.n(this.f24059d, w0Var.f24059d) && android.support.v4.media.session.a.n(this.f24060e, w0Var.f24060e) && android.support.v4.media.session.a.n(this.f24061f, w0Var.f24061f) && android.support.v4.media.session.a.n(this.f24062g, w0Var.f24062g) && android.support.v4.media.session.a.n(this.f24063h, w0Var.f24063h) && android.support.v4.media.session.a.n(this.f24064i, w0Var.f24064i) && android.support.v4.media.session.a.n(this.f24065j, w0Var.f24065j);
    }

    public final List f() {
        return this.f24059d;
    }

    public final List g() {
        return this.f24060e;
    }

    public final List h() {
        return this.f24061f;
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f24065j) + ((android.support.v4.media.session.a.p(this.f24064i) + ((android.support.v4.media.session.a.p(this.f24063h) + ((android.support.v4.media.session.a.p(this.f24062g) + ((android.support.v4.media.session.a.p(this.f24061f) + ((android.support.v4.media.session.a.p(this.f24060e) + ((android.support.v4.media.session.a.p(this.f24059d) + ((android.support.v4.media.session.a.p(this.f24058c) + ((android.support.v4.media.session.a.p(this.f24057b) + ((android.support.v4.media.session.a.p(this.f24056a) + (w0.class.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final List i() {
        return this.f24063h;
    }

    public final C1652u0 j() {
        return this.f24057b;
    }

    public final List k() {
        return CollectionsKt.listOf(this.f24056a, this.f24057b, this.f24058c, this.f24059d, this.f24060e, this.f24061f, this.f24062g, this.f24063h, this.f24064i, this.f24065j);
    }

    public final String toString() {
        return "PlatformMapViewCreationParams(initialCameraPosition=" + this.f24056a + ", mapConfiguration=" + this.f24057b + ", initialCircles=" + this.f24058c + ", initialMarkers=" + this.f24059d + ", initialPolygons=" + this.f24060e + ", initialPolylines=" + this.f24061f + ", initialHeatmaps=" + this.f24062g + ", initialTileOverlays=" + this.f24063h + ", initialClusterManagers=" + this.f24064i + ", initialGroundOverlays=" + this.f24065j + ")";
    }
}
