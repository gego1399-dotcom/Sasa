package I1;

import D4.AbstractC0257e;
import android.graphics.Insets;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f6916e = new b(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f6917a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6918b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6919c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6920d;

    public b(int i10, int i11, int i12, int i13) {
        this.f6917a = i10;
        this.f6918b = i11;
        this.f6919c = i12;
        this.f6920d = i13;
    }

    public static b a(b bVar, b bVar2) {
        return c(Math.max(bVar.f6917a, bVar2.f6917a), Math.max(bVar.f6918b, bVar2.f6918b), Math.max(bVar.f6919c, bVar2.f6919c), Math.max(bVar.f6920d, bVar2.f6920d));
    }

    public static b b(b bVar, b bVar2) {
        return c(Math.min(bVar.f6917a, bVar2.f6917a), Math.min(bVar.f6918b, bVar2.f6918b), Math.min(bVar.f6919c, bVar2.f6919c), Math.min(bVar.f6920d, bVar2.f6920d));
    }

    public static b c(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f6916e : new b(i10, i11, i12, i13);
    }

    public static b d(Insets insets) {
        int i10;
        int i11;
        int i12;
        int i13;
        i10 = insets.left;
        i11 = insets.top;
        i12 = insets.right;
        i13 = insets.bottom;
        return c(i10, i11, i12, i13);
    }

    public final Insets e() {
        return AbstractC0257e.i(this.f6917a, this.f6918b, this.f6919c, this.f6920d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f6920d == bVar.f6920d && this.f6917a == bVar.f6917a && this.f6919c == bVar.f6919c && this.f6918b == bVar.f6918b;
    }

    public final int hashCode() {
        return (((((this.f6917a * 31) + this.f6918b) * 31) + this.f6919c) * 31) + this.f6920d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f6917a);
        sb2.append(", top=");
        sb2.append(this.f6918b);
        sb2.append(", right=");
        sb2.append(this.f6919c);
        sb2.append(", bottom=");
        return j0.f.j(sb2, this.f6920d, '}');
    }
}
