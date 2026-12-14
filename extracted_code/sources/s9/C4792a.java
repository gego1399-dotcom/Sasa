package s9;

import I9.h;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: s9.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4792a {

    /* renamed from: a, reason: collision with root package name */
    public final String f54857a;

    /* renamed from: b, reason: collision with root package name */
    public final h f54858b;

    public C4792a(String str, h hVar) {
        this.f54857a = str;
        this.f54858b = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4792a)) {
            return false;
        }
        C4792a c4792a = (C4792a) obj;
        return Intrinsics.areEqual(this.f54857a, c4792a.f54857a) && Intrinsics.areEqual(this.f54858b, c4792a.f54858b);
    }

    public final int hashCode() {
        return this.f54858b.hashCode() + (this.f54857a.hashCode() * 31);
    }

    public final String toString() {
        return "RedirectRequest(redirectUrl=" + this.f54857a + ", resultHandler=" + this.f54858b + ")";
    }
}
