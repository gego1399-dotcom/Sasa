package I4;

import R1.H0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final F4.b f7500a;

    /* renamed from: b, reason: collision with root package name */
    public final H0 f7501b;

    public l(F4.b bVar, H0 _windowInsetsCompat) {
        Intrinsics.d(_windowInsetsCompat, "_windowInsetsCompat");
        this.f7500a = bVar;
        this.f7501b = _windowInsetsCompat;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(l.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        l lVar = (l) obj;
        return Intrinsics.areEqual(this.f7500a, lVar.f7500a) && Intrinsics.areEqual(this.f7501b, lVar.f7501b);
    }

    public final int hashCode() {
        return this.f7501b.hashCode() + (this.f7500a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics( bounds=" + this.f7500a + ", windowInsetsCompat=" + this.f7501b + ')';
    }
}
