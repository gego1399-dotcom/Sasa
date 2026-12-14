package D3;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f3266a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3267b;

    /* renamed from: c, reason: collision with root package name */
    public final float f3268c;

    public f(float f6, int i10, int i11) {
        this.f3266a = i10;
        this.f3267b = i11;
        this.f3268c = f6;
    }

    public static f a(int i10) {
        int i11 = (i10 >> 13) & 7;
        if (i11 == 0) {
            return null;
        }
        return new f(((i10 & 511) * ((i10 & 512) != 0 ? -1 : 1)) / 10.0f, i11, (i10 >> 10) & 7);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f3266a == fVar.f3266a && this.f3267b == fVar.f3267b && Float.compare(this.f3268c, fVar.f3268c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3268c) + (((this.f3266a * 31) + this.f3267b) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GainField{name=");
        sb2.append(this.f3266a);
        sb2.append(", originator=");
        sb2.append(this.f3267b);
        sb2.append(", gain=");
        return AbstractC0032a.g(sb2, this.f3268c, '}');
    }
}
