package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.p0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1643p0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f24007a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24008b;

    /* renamed from: c, reason: collision with root package name */
    public final C1633k0 f24009c;

    public C1643p0(String str, String str2, C1633k0 c1633k0) {
        this.f24007a = str;
        this.f24008b = str2;
        this.f24009c = c1633k0;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f24007a, this.f24008b, this.f24009c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1643p0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1643p0 c1643p0 = (C1643p0) obj;
        return android.support.v4.media.session.a.n(this.f24007a, c1643p0.f24007a) && android.support.v4.media.session.a.n(this.f24008b, c1643p0.f24008b) && android.support.v4.media.session.a.n(this.f24009c, c1643p0.f24009c);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f24009c) + ((android.support.v4.media.session.a.p(this.f24008b) + ((android.support.v4.media.session.a.p(this.f24007a) + (C1643p0.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("PlatformInfoWindow(title=", this.f24007a, ", snippet=", this.f24008b, ", anchor=");
        p10.append(this.f24009c);
        p10.append(")");
        return p10.toString();
    }
}
