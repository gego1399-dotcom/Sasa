package O0;

import A.AbstractC0032a;
import A.B;
import j0.f;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final float f11002a;

    /* renamed from: b, reason: collision with root package name */
    public final float f11003b;

    /* renamed from: c, reason: collision with root package name */
    public final long f11004c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11005d;

    public b(float f6, float f10, int i10, long j10) {
        this.f11002a = f6;
        this.f11003b = f10;
        this.f11004c = j10;
        this.f11005d = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return bVar.f11002a == this.f11002a && bVar.f11003b == this.f11003b && bVar.f11004c == this.f11004c && bVar.f11005d == this.f11005d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f11005d) + B.f(AbstractC0032a.c(this.f11003b, Float.hashCode(this.f11002a) * 31, 31), 31, this.f11004c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RotaryScrollEvent(verticalScrollPixels=");
        sb2.append(this.f11002a);
        sb2.append(",horizontalScrollPixels=");
        sb2.append(this.f11003b);
        sb2.append(",uptimeMillis=");
        sb2.append(this.f11004c);
        sb2.append(",deviceId=");
        return f.j(sb2, this.f11005d, ')');
    }
}
