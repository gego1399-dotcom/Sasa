package nf;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: i, reason: collision with root package name */
    public static final f[] f53025i = {new f(3, 5, 8, false, 8, 1, 3, 5), new f(5, 7, 10, false, 10, 1, 5, 7), new f(5, 7, 16, true, 6, 1, 5, 7), new f(8, 10, 12, false, 12, 1, 8, 10), new f(10, 11, 14, true, 6, 2, 10, 11), new f(12, 12, 14, false, 14, 1, 12, 12), new f(16, 14, 24, true, 10, 1, 16, 14), new f(18, 14, 16, false, 16, 1, 18, 14), new f(22, 18, 18, false, 18, 1, 22, 18), new f(22, 18, 16, true, 10, 2, 22, 18), new f(30, 20, 20, false, 20, 1, 30, 20), new f(32, 24, 16, true, 14, 2, 32, 24), new f(36, 24, 22, false, 22, 1, 36, 24), new f(44, 28, 24, false, 24, 1, 44, 28), new f(49, 28, 22, true, 14, 2, 49, 28), new f(62, 36, 14, false, 14, 4, 62, 36), new f(86, 42, 16, false, 16, 4, 86, 42), new f(114, 48, 18, false, 18, 4, 114, 48), new f(144, 56, 20, false, 20, 4, 144, 56), new f(174, 68, 22, false, 22, 4, 174, 68), new f(204, 84, 24, false, 24, 4, 102, 42), new f(280, 112, 14, false, 14, 16, 140, 56), new f(368, 144, 16, false, 16, 16, 92, 36), new f(456, 192, 18, false, 18, 16, 114, 48), new f(576, 224, 20, false, 20, 16, 144, 56), new f(696, 272, 22, false, 22, 16, 174, 68), new f(816, 336, 24, false, 24, 16, 136, 56), new f(1050, 408, 18, false, 18, 36, 175, 68), new f(1304, 496, 20, false, 20, 36, 163, 62), new C4431b(1558, 620, 22, false, 22, 36, -1, 62)};

    /* renamed from: a, reason: collision with root package name */
    public final boolean f53026a;

    /* renamed from: b, reason: collision with root package name */
    public final int f53027b;

    /* renamed from: c, reason: collision with root package name */
    public final int f53028c;

    /* renamed from: d, reason: collision with root package name */
    public final int f53029d;

    /* renamed from: e, reason: collision with root package name */
    public final int f53030e;

    /* renamed from: f, reason: collision with root package name */
    public final int f53031f;

    /* renamed from: g, reason: collision with root package name */
    public final int f53032g;

    /* renamed from: h, reason: collision with root package name */
    public final int f53033h;

    public f(int i10, int i11, int i12, boolean z5, int i13, int i14, int i15, int i16) {
        this.f53026a = z5;
        this.f53027b = i10;
        this.f53028c = i11;
        this.f53029d = i12;
        this.f53030e = i13;
        this.f53031f = i14;
        this.f53032g = i15;
        this.f53033h = i16;
    }

    public static f e(int i10, g gVar) {
        for (int i11 = 0; i11 < 30; i11++) {
            f fVar = f53025i[i11];
            if (!(gVar == g.f53035b && fVar.f53026a) && ((gVar != g.f53036c || fVar.f53026a) && i10 <= fVar.f53027b)) {
                return fVar;
            }
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i10)));
    }

    public int a(int i10) {
        return this.f53032g;
    }

    public final int b() {
        int i10 = this.f53031f;
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 4) {
                if (i10 == 16) {
                    return 4;
                }
                if (i10 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i11;
    }

    public int c() {
        return this.f53027b / this.f53032g;
    }

    public final int d() {
        int i10 = this.f53031f;
        if (i10 == 1 || i10 == 2) {
            return 1;
        }
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f53026a ? "Rectangular Symbol:" : "Square Symbol:");
        sb2.append(" data region ");
        int i10 = this.f53029d;
        sb2.append(i10);
        sb2.append('x');
        int i11 = this.f53030e;
        sb2.append(i11);
        sb2.append(", symbol size ");
        sb2.append((b() * i10) + (b() << 1));
        sb2.append('x');
        sb2.append((d() * i11) + (d() << 1));
        sb2.append(", symbol data size ");
        sb2.append(b() * i10);
        sb2.append('x');
        sb2.append(d() * i11);
        sb2.append(", codewords ");
        sb2.append(this.f53027b);
        sb2.append('+');
        sb2.append(this.f53028c);
        return sb2.toString();
    }
}
