package h0;

import S0.C0889y;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f45966a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f45967b;

    /* renamed from: c, reason: collision with root package name */
    public final int f45968c;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f45969d;

    /* renamed from: e, reason: collision with root package name */
    public final int f45970e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f45971f;

    /* renamed from: g, reason: collision with root package name */
    public int f45972g;

    /* renamed from: h, reason: collision with root package name */
    public int f45973h;

    /* renamed from: i, reason: collision with root package name */
    public int f45974i;

    /* renamed from: j, reason: collision with root package name */
    public final C0889y f45975j;

    /* renamed from: k, reason: collision with root package name */
    public int f45976k;

    /* renamed from: l, reason: collision with root package name */
    public int f45977l;
    public int m;
    public boolean n;

    public w0(x0 x0Var) {
        this.f45966a = x0Var;
        this.f45967b = x0Var.f45979a;
        int i10 = x0Var.f45980b;
        this.f45968c = i10;
        this.f45969d = x0Var.f45981c;
        this.f45970e = x0Var.f45982d;
        this.f45973h = i10;
        this.f45974i = -1;
        this.f45975j = new C0889y();
    }

    public final C3472a a(int i10) {
        ArrayList arrayList = this.f45966a.f45987i;
        int e10 = z0.e(arrayList, i10, this.f45968c);
        if (e10 >= 0) {
            return (C3472a) arrayList.get(e10);
        }
        C3472a c3472a = new C3472a(i10);
        arrayList.add(-(e10 + 1), c3472a);
        return c3472a;
    }

    public final Object b(int i10, int[] iArr) {
        int i11 = i10 * 5;
        int i12 = iArr[i11 + 1];
        if ((268435456 & i12) != 0) {
            return this.f45969d[i11 >= iArr.length ? iArr.length : iArr[i11 + 4] + Integer.bitCount(i12 >> 29)];
        }
        return C3498n.f45850a;
    }

    public final void c() {
        this.f45971f = true;
        x0 x0Var = this.f45966a;
        x0Var.getClass();
        if (this.f45966a != x0Var || x0Var.f45983e <= 0) {
            AbstractC3508t.c("Unexpected reader close()");
        }
        x0Var.f45983e--;
        this.f45969d = new Object[0];
    }

    public final boolean d(int i10) {
        return (this.f45967b[(i10 * 5) + 1] & 67108864) != 0;
    }

    public final void e() {
        if (this.f45976k == 0) {
            if (!(this.f45972g == this.f45973h)) {
                AbstractC3508t.c("endGroup() not called at the end of a group");
            }
            int i10 = (this.f45974i * 5) + 2;
            int[] iArr = this.f45967b;
            int i11 = iArr[i10];
            this.f45974i = i11;
            int i12 = this.f45968c;
            this.f45973h = i11 < 0 ? i12 : z0.a(i11, iArr) + i11;
            int b7 = this.f45975j.b();
            if (b7 < 0) {
                this.f45977l = 0;
                this.m = 0;
            } else {
                this.f45977l = b7;
                this.m = i11 >= i12 - 1 ? this.f45970e : iArr[((i11 + 1) * 5) + 4];
            }
        }
    }

    public final Object f() {
        int i10 = this.f45972g;
        if (i10 < this.f45973h) {
            return b(i10, this.f45967b);
        }
        return 0;
    }

    public final int g() {
        int i10 = this.f45972g;
        if (i10 >= this.f45973h) {
            return 0;
        }
        return this.f45967b[i10 * 5];
    }

    public final Object h(int i10, int i11) {
        int[] iArr = this.f45967b;
        int c2 = z0.c(i10, iArr);
        int i12 = i10 + 1;
        int i13 = c2 + i11;
        return i13 < (i12 < this.f45968c ? iArr[(i12 * 5) + 4] : this.f45970e) ? this.f45969d[i13] : C3498n.f45850a;
    }

    public final int i(int i10) {
        return this.f45967b[i10 * 5];
    }

    public final boolean j(int i10) {
        return (this.f45967b[(i10 * 5) + 1] & 134217728) != 0;
    }

    public final boolean k(int i10) {
        return (this.f45967b[(i10 * 5) + 1] & 536870912) != 0;
    }

    public final boolean l(int i10) {
        return (this.f45967b[(i10 * 5) + 1] & 1073741824) != 0;
    }

    public final Object m() {
        int i10;
        if (this.f45976k > 0 || (i10 = this.f45977l) >= this.m) {
            this.n = false;
            return C3498n.f45850a;
        }
        this.n = true;
        Object[] objArr = this.f45969d;
        this.f45977l = i10 + 1;
        return objArr[i10];
    }

    public final Object n(int i10) {
        int i11 = i10 * 5;
        int[] iArr = this.f45967b;
        int i12 = iArr[i11 + 1] & 1073741824;
        if (i12 != 0) {
            return i12 != 0 ? this.f45969d[iArr[i11 + 4]] : C3498n.f45850a;
        }
        return null;
    }

    public final int o(int i10) {
        return this.f45967b[(i10 * 5) + 1] & 67108863;
    }

    public final Object p(int i10, int[] iArr) {
        int i11 = i10 * 5;
        int i12 = iArr[i11 + 1];
        if ((536870912 & i12) == 0) {
            return null;
        }
        return this.f45969d[Integer.bitCount(i12 >> 30) + iArr[i11 + 4]];
    }

    public final int q(int i10) {
        return this.f45967b[(i10 * 5) + 2];
    }

    public final void r(int i10) {
        if (!(this.f45976k == 0)) {
            AbstractC3508t.c("Cannot reposition while in an empty region");
        }
        this.f45972g = i10;
        int[] iArr = this.f45967b;
        int i11 = this.f45968c;
        int i12 = i10 < i11 ? iArr[(i10 * 5) + 2] : -1;
        if (i12 != this.f45974i) {
            this.f45974i = i12;
            if (i12 < 0) {
                this.f45973h = i11;
            } else {
                this.f45973h = z0.a(i12, iArr) + i12;
            }
            this.f45977l = 0;
            this.m = 0;
        }
    }

    public final int s() {
        if (!(this.f45976k == 0)) {
            AbstractC3508t.c("Cannot skip while in an empty region");
        }
        int i10 = this.f45972g;
        int[] iArr = this.f45967b;
        int i11 = (iArr[(i10 * 5) + 1] & 1073741824) == 0 ? iArr[(i10 * 5) + 1] & 67108863 : 1;
        this.f45972g = z0.a(i10, iArr) + i10;
        return i11;
    }

    public final void t() {
        if (!(this.f45976k == 0)) {
            AbstractC3508t.c("Cannot skip the enclosing group while in an empty region");
        }
        this.f45972g = this.f45973h;
        this.f45977l = 0;
        this.m = 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SlotReader(current=");
        sb2.append(this.f45972g);
        sb2.append(", key=");
        sb2.append(g());
        sb2.append(", parent=");
        sb2.append(this.f45974i);
        sb2.append(", end=");
        return j0.f.j(sb2, this.f45973h, ')');
    }

    public final void u() {
        if (this.f45976k <= 0) {
            int i10 = this.f45974i;
            int i11 = this.f45972g;
            int[] iArr = this.f45967b;
            if (!(iArr[(i11 * 5) + 2] == i10)) {
                AbstractC3491j0.a("Invalid slot table detected");
            }
            int i12 = this.f45977l;
            int i13 = this.m;
            C0889y c0889y = this.f45975j;
            if (i12 == 0 && i13 == 0) {
                c0889y.c(-1);
            } else {
                c0889y.c(i12);
            }
            this.f45974i = i11;
            this.f45973h = z0.a(i11, iArr) + i11;
            int i14 = i11 + 1;
            this.f45972g = i14;
            this.f45977l = z0.c(i11, iArr);
            this.m = i11 >= this.f45968c - 1 ? this.f45970e : iArr[(i14 * 5) + 4];
        }
    }
}
