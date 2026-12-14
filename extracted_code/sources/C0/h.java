package C0;

import A.AbstractC0032a;
import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class h extends e {

    /* renamed from: a, reason: collision with root package name */
    public final float f2207a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2208b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2209c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2210d;

    public h(float f6, float f10, int i10, int i11, int i12) {
        f10 = (i12 & 2) != 0 ? 4.0f : f10;
        i10 = (i12 & 4) != 0 ? 0 : i10;
        i11 = (i12 & 8) != 0 ? 0 : i11;
        this.f2207a = f6;
        this.f2208b = f10;
        this.f2209c = i10;
        this.f2210d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f2207a == hVar.f2207a && this.f2208b == hVar.f2208b && this.f2209c == hVar.f2209c && this.f2210d == hVar.f2210d && Intrinsics.areEqual(null, null);
    }

    public final int hashCode() {
        return B.e(this.f2210d, B.e(this.f2209c, AbstractC0032a.c(this.f2208b, Float.hashCode(this.f2207a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Stroke(width=");
        sb2.append(this.f2207a);
        sb2.append(", miter=");
        sb2.append(this.f2208b);
        sb2.append(", cap=");
        String str = "Unknown";
        int i10 = this.f2209c;
        sb2.append((Object) (i10 == 0 ? "Butt" : i10 == 1 ? "Round" : i10 == 2 ? "Square" : "Unknown"));
        sb2.append(", join=");
        int i11 = this.f2210d;
        if (i11 == 0) {
            str = "Miter";
        } else if (i11 == 1) {
            str = "Round";
        } else if (i11 == 2) {
            str = "Bevel";
        }
        sb2.append((Object) str);
        sb2.append(", pathEffect=null)");
        return sb2.toString();
    }
}
