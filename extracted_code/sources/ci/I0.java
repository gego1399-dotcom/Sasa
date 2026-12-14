package ci;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class I0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f23795a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f23796b;

    /* renamed from: c, reason: collision with root package name */
    public final double f23797c;

    /* renamed from: d, reason: collision with root package name */
    public final double f23798d;

    public I0(boolean z5, boolean z6, double d7, double d8) {
        this.f23795a = z5;
        this.f23796b = z6;
        this.f23797c = d7;
        this.f23798d = d8;
    }

    public final List a() {
        return CollectionsKt.listOf(Boolean.valueOf(this.f23795a), Boolean.valueOf(this.f23796b), Double.valueOf(this.f23797c), Double.valueOf(this.f23798d));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), I0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        I0 i02 = (I0) obj;
        return android.support.v4.media.session.a.n(Boolean.valueOf(this.f23795a), Boolean.valueOf(i02.f23795a)) && android.support.v4.media.session.a.n(Boolean.valueOf(this.f23796b), Boolean.valueOf(i02.f23796b)) && android.support.v4.media.session.a.n(Double.valueOf(this.f23797c), Double.valueOf(i02.f23797c)) && android.support.v4.media.session.a.n(Double.valueOf(this.f23798d), Double.valueOf(i02.f23798d));
    }

    public final int hashCode() {
        return android.support.v4.media.session.a.p(Double.valueOf(this.f23798d)) + Re.j.i(this.f23797c, (android.support.v4.media.session.a.p(Boolean.valueOf(this.f23796b)) + ((android.support.v4.media.session.a.p(Boolean.valueOf(this.f23795a)) + (I0.class.hashCode() * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "PlatformTileLayer(visible=" + this.f23795a + ", fadeIn=" + this.f23796b + ", transparency=" + this.f23797c + ", zIndex=" + this.f23798d + ")";
    }
}
