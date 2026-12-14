package F4;

import Rh.C;
import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f4942a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4943b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4944c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4945d;

    public b(Rect rect) {
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = rect.right;
        int i13 = rect.bottom;
        this.f4942a = i10;
        this.f4943b = i11;
        this.f4944c = i12;
        this.f4945d = i13;
        if (i10 > i12) {
            throw new IllegalArgumentException(j0.f.g(i10, "Left must be less than or equal to right, left: ", i12, ", right: ").toString());
        }
        if (i11 > i13) {
            throw new IllegalArgumentException(j0.f.g(i11, "top must be less than or equal to bottom, top: ", i13, ", bottom: ").toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(b.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        b bVar = (b) obj;
        return this.f4942a == bVar.f4942a && this.f4943b == bVar.f4943b && this.f4944c == bVar.f4944c && this.f4945d == bVar.f4945d;
    }

    public final int hashCode() {
        return (((((this.f4942a * 31) + this.f4943b) * 31) + this.f4944c) * 31) + this.f4945d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b.class.getSimpleName());
        sb2.append(" { [");
        sb2.append(this.f4942a);
        sb2.append(',');
        sb2.append(this.f4943b);
        sb2.append(',');
        sb2.append(this.f4944c);
        sb2.append(',');
        return C.k(this.f4945d, "] }", sb2);
    }
}
