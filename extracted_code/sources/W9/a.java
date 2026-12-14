package W9;

import aa.C1137c;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final C1137c f17798a;

    /* renamed from: b, reason: collision with root package name */
    public final Y9.c f17799b;

    public a(C1137c c1137c, Y9.c cVar) {
        this.f17798a = c1137c;
        this.f17799b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f17798a, aVar.f17798a) && Intrinsics.areEqual(this.f17799b, aVar.f17799b);
    }

    public final int hashCode() {
        return this.f17799b.hashCode() + (this.f17798a.hashCode() * 31);
    }

    public final String toString() {
        return "ButtonItem(style=" + this.f17798a + ", state=" + this.f17799b + ")";
    }
}
