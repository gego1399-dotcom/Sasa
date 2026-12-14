package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.e0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1621e0 {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1623f0 f23900a;

    /* renamed from: b, reason: collision with root package name */
    public final K f23901b;

    /* renamed from: c, reason: collision with root package name */
    public final Double f23902c;

    public C1621e0(EnumC1623f0 enumC1623f0, K k10, Double d7) {
        this.f23900a = enumC1623f0;
        this.f23901b = k10;
        this.f23902c = d7;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f23900a, this.f23901b, this.f23902c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C1621e0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1621e0 c1621e0 = (C1621e0) obj;
        return android.support.v4.media.session.a.n(this.f23900a, c1621e0.f23900a) && android.support.v4.media.session.a.n(this.f23901b, c1621e0.f23901b) && android.support.v4.media.session.a.n(this.f23902c, c1621e0.f23902c);
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(this.f23902c) + ((android.support.v4.media.session.a.p(this.f23901b) + ((android.support.v4.media.session.a.p(this.f23900a) + (C1621e0.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PlatformCap(type=" + this.f23900a + ", bitmapDescriptor=" + this.f23901b + ", refWidth=" + this.f23902c + ")";
    }
}
