package R1;

import android.graphics.Point;

/* loaded from: classes3.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final int f13080a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13081b;

    /* renamed from: c, reason: collision with root package name */
    public final Point f13082c;

    public A(int i10, int i11, Point point) {
        int i12 = point.x;
        int i13 = point.y;
        this.f13080a = i10;
        this.f13081b = i11;
        this.f13082c = new Point(i12, i13);
    }

    public final int a() {
        return this.f13081b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A) {
            A a2 = (A) obj;
            if (this.f13080a == a2.f13080a && this.f13081b == a2.f13081b && this.f13082c.equals(a2.f13082c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13082c.hashCode() + (((this.f13080a * 31) + this.f13081b) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RoundedCornerCompat{position=");
        int i10 = this.f13080a;
        sb2.append(i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? "Invalid" : "BottomLeft" : "BottomRight" : "TopRight" : "TopLeft");
        sb2.append(", radius=");
        sb2.append(this.f13081b);
        sb2.append(", center=");
        sb2.append(this.f13082c);
        sb2.append('}');
        return sb2.toString();
    }
}
