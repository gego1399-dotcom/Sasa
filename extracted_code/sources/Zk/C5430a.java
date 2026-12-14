package zk;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;

/* renamed from: zk.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5430a {

    /* renamed from: a, reason: collision with root package name */
    public final C5432c f59200a;

    /* renamed from: b, reason: collision with root package name */
    public final C5435f f59201b;

    static {
        C5432c.j(AbstractC5437h.f59223f);
    }

    public C5430a(C5432c packageName, C5435f c5435f) {
        Intrinsics.d(packageName, "packageName");
        this.f59200a = packageName;
        this.f59201b = c5435f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5430a)) {
            return false;
        }
        C5430a c5430a = (C5430a) obj;
        return Intrinsics.areEqual(this.f59200a, c5430a.f59200a) && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f59201b, c5430a.f59201b) && Intrinsics.areEqual(null, null);
    }

    public final int hashCode() {
        return (this.f59201b.hashCode() + (this.f59200a.hashCode() * 961)) * 31;
    }

    public final String toString() {
        String str = p.j1(this.f59200a.b(), '.', '/') + "/" + this.f59201b;
        Intrinsics.c(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }
}
