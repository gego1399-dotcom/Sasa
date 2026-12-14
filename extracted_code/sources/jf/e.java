package jf;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final e f50060e = new e(f.f50065b, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f50061a;

    /* renamed from: b, reason: collision with root package name */
    public final f f50062b;

    /* renamed from: c, reason: collision with root package name */
    public final int f50063c;

    /* renamed from: d, reason: collision with root package name */
    public final int f50064d;

    public e(f fVar, int i10, int i11, int i12) {
        this.f50062b = fVar;
        this.f50061a = i10;
        this.f50063c = i11;
        this.f50064d = i12;
    }

    public final e a(int i10) {
        f fVar = this.f50062b;
        int i11 = this.f50061a;
        int i12 = this.f50064d;
        if (i11 == 4 || i11 == 2) {
            int[] iArr = c.f50055b[i11];
            i11 = 0;
            int i13 = iArr[0];
            int i14 = 65535 & i13;
            int i15 = i13 >> 16;
            fVar.getClass();
            i12 += i15;
            fVar = new d(fVar, i14, i15);
        }
        int i16 = this.f50063c;
        int i17 = (i16 == 0 || i16 == 31) ? 18 : i16 == 62 ? 9 : 8;
        int i18 = i16 + 1;
        e eVar = new e(fVar, i11, i18, i12 + i17);
        return i18 == 2078 ? eVar.b(i10 + 1) : eVar;
    }

    public final e b(int i10) {
        int i11 = this.f50063c;
        if (i11 == 0) {
            return this;
        }
        f fVar = this.f50062b;
        fVar.getClass();
        return new e(new C3942a(fVar, i10 - i11, i11), this.f50061a, 0, this.f50064d);
    }

    public final boolean c(e eVar) {
        int i10;
        int i11 = this.f50064d + (c.f50055b[this.f50061a][eVar.f50061a] >> 16);
        int i12 = eVar.f50063c;
        if (i12 > 0 && ((i10 = this.f50063c) == 0 || i10 > i12)) {
            i11 += 10;
        }
        return i11 <= eVar.f50064d;
    }

    public final e d(int i10, int i11) {
        int i12 = this.f50064d;
        f fVar = this.f50062b;
        int i13 = this.f50061a;
        if (i10 != i13) {
            int i14 = c.f50055b[i13][i10];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            fVar.getClass();
            i12 += i16;
            fVar = new d(fVar, i15, i16);
        }
        int i17 = i10 == 2 ? 4 : 5;
        fVar.getClass();
        return new e(new d(fVar, i11, i17), i10, 0, i12 + i17);
    }

    public final e e(int i10, int i11) {
        int i12 = this.f50061a;
        int i13 = i12 == 2 ? 4 : 5;
        int i14 = c.f50057d[i12][i10];
        f fVar = this.f50062b;
        fVar.getClass();
        return new e(new d(new d(fVar, i14, i13), i11, 5), i12, 0, this.f50064d + i13 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", c.f50054a[this.f50061a], Integer.valueOf(this.f50064d), Integer.valueOf(this.f50063c));
    }
}
