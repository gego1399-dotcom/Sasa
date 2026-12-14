package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.o0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1641o0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f24001a;

    /* renamed from: b, reason: collision with root package name */
    public final List f24002b;

    /* renamed from: c, reason: collision with root package name */
    public final long f24003c;

    public C1641o0(List list, List list2, long j10) {
        this.f24001a = list;
        this.f24002b = list2;
        this.f24003c = j10;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f24001a, this.f24002b, Long.valueOf(this.f24003c));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1641o0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1641o0 c1641o0 = (C1641o0) obj;
        return android.support.v4.media.session.a.n(this.f24001a, c1641o0.f24001a) && android.support.v4.media.session.a.n(this.f24002b, c1641o0.f24002b) && android.support.v4.media.session.a.n(Long.valueOf(this.f24003c), Long.valueOf(c1641o0.f24003c));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Long.valueOf(this.f24003c)) + ((android.support.v4.media.session.a.p(this.f24002b) + ((android.support.v4.media.session.a.p(this.f24001a) + (C1641o0.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlatformHeatmapGradient(colors=");
        sb2.append(this.f24001a);
        sb2.append(", startPoints=");
        sb2.append(this.f24002b);
        sb2.append(", colorMapSize=");
        return Rh.C.l(this.f24003c, ")", sb2);
    }
}
