package androidx.recyclerview.widget;

/* renamed from: androidx.recyclerview.widget.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1366h implements W {

    /* renamed from: a, reason: collision with root package name */
    public final W f22233a;

    /* renamed from: b, reason: collision with root package name */
    public int f22234b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f22235c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f22236d = -1;

    /* renamed from: e, reason: collision with root package name */
    public Object f22237e = null;

    public C1366h(W w6) {
        this.f22233a = w6;
    }

    @Override // androidx.recyclerview.widget.W
    public final void a(int i10, int i11) {
        int i12;
        if (this.f22234b == 1 && i10 >= (i12 = this.f22235c)) {
            int i13 = this.f22236d;
            if (i10 <= i12 + i13) {
                this.f22236d = i13 + i11;
                this.f22235c = Math.min(i10, i12);
                return;
            }
        }
        e();
        this.f22235c = i10;
        this.f22236d = i11;
        this.f22234b = 1;
    }

    @Override // androidx.recyclerview.widget.W
    public final void b(int i10, int i11) {
        int i12;
        if (this.f22234b == 2 && (i12 = this.f22235c) >= i10 && i12 <= i10 + i11) {
            this.f22236d += i11;
            this.f22235c = i10;
        } else {
            e();
            this.f22235c = i10;
            this.f22236d = i11;
            this.f22234b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.W
    public final void c(int i10, int i11, Object obj) {
        int i12;
        int i13;
        int i14;
        if (this.f22234b == 3 && i10 <= (i13 = this.f22236d + (i12 = this.f22235c)) && (i14 = i10 + i11) >= i12 && this.f22237e == obj) {
            this.f22235c = Math.min(i10, i12);
            this.f22236d = Math.max(i13, i14) - this.f22235c;
            return;
        }
        e();
        this.f22235c = i10;
        this.f22236d = i11;
        this.f22237e = obj;
        this.f22234b = 3;
    }

    @Override // androidx.recyclerview.widget.W
    public final void d(int i10, int i11) {
        e();
        this.f22233a.d(i10, i11);
    }

    public final void e() {
        int i10 = this.f22234b;
        if (i10 == 0) {
            return;
        }
        W w6 = this.f22233a;
        if (i10 == 1) {
            w6.a(this.f22235c, this.f22236d);
        } else if (i10 == 2) {
            w6.b(this.f22235c, this.f22236d);
        } else if (i10 == 3) {
            w6.c(this.f22235c, this.f22236d, this.f22237e);
        }
        this.f22237e = null;
        this.f22234b = 0;
    }
}
