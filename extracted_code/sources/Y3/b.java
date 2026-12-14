package Y3;

import A.AbstractC0032a;
import A.B;
import Rh.C;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f18594a;

    /* renamed from: b, reason: collision with root package name */
    public final float f18595b;

    /* renamed from: c, reason: collision with root package name */
    public final float f18596c;

    /* renamed from: d, reason: collision with root package name */
    public final float f18597d;

    /* renamed from: e, reason: collision with root package name */
    public final long f18598e;

    public b(float f6, float f10, float f11, int i10, long j10) {
        this.f18594a = i10;
        this.f18595b = f6;
        this.f18596c = f10;
        this.f18597d = f11;
        this.f18598e = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            return this.f18596c == bVar.f18596c && this.f18597d == bVar.f18597d && this.f18595b == bVar.f18595b && this.f18594a == bVar.f18594a && this.f18598e == bVar.f18598e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f18598e) + B.e(this.f18594a, AbstractC0032a.c(this.f18595b, AbstractC0032a.c(this.f18597d, Float.hashCode(this.f18596c) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NavigationEvent(touchX=");
        sb2.append(this.f18596c);
        sb2.append(", touchY=");
        sb2.append(this.f18597d);
        sb2.append(", progress=");
        sb2.append(this.f18595b);
        sb2.append(", swipeEdge=");
        sb2.append(this.f18594a);
        sb2.append(", frameTimeMillis=");
        return C.r(sb2, this.f18598e, ')');
    }
}
