package I4;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final F4.b f7481a;

    /* renamed from: b, reason: collision with root package name */
    public final b f7482b;

    /* renamed from: c, reason: collision with root package name */
    public final b f7483c;

    public c(F4.b bVar, b bVar2, b bVar3) {
        int i10 = bVar.f4943b;
        this.f7481a = bVar;
        this.f7482b = bVar2;
        this.f7483c = bVar3;
        int i11 = bVar.f4944c;
        int i12 = bVar.f4942a;
        if (i11 - i12 == 0 && bVar.f4945d - i10 == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (i12 != 0 && i10 != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    public final Rect a() {
        F4.b bVar = this.f7481a;
        return new Rect(bVar.f4942a, bVar.f4943b, bVar.f4944c, bVar.f4945d);
    }

    public final b b() {
        F4.b bVar = this.f7481a;
        return (bVar.f4944c - bVar.f4942a == 0 || bVar.f4945d - bVar.f4943b == 0) ? b.f7473c : b.f7474d;
    }

    public final b c() {
        return this.f7483c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(c.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f7481a, cVar.f7481a) && Intrinsics.areEqual(this.f7482b, cVar.f7482b) && Intrinsics.areEqual(this.f7483c, cVar.f7483c);
    }

    public final int hashCode() {
        return this.f7483c.hashCode() + ((this.f7482b.hashCode() + (this.f7481a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return c.class.getSimpleName() + " { " + this.f7481a + ", type=" + this.f7482b + ", state=" + this.f7483c + " }";
    }
}
