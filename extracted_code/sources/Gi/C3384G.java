package gi;

import kotlin.collections.CollectionsKt;

/* renamed from: gi.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3384G {

    /* renamed from: a, reason: collision with root package name */
    public final String f45385a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC3382E f45386b;

    public C3384G(String str, EnumC3382E enumC3382E) {
        this.f45385a = str;
        this.f45386b = enumC3382E;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3384G)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C3384G c3384g = (C3384G) obj;
        return android.support.v4.media.session.a.o(CollectionsKt.listOf(this.f45385a, this.f45386b), CollectionsKt.listOf(c3384g.f45385a, c3384g.f45386b));
    }

    public final int hashCode() {
        return CollectionsKt.listOf(this.f45385a, this.f45386b).hashCode();
    }

    public final String toString() {
        return "StringListResult(jsonEncodedValue=" + this.f45385a + ", type=" + this.f45386b + ")";
    }
}
