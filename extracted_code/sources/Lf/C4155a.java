package lf;

import j0.f;

/* renamed from: lf.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4155a {

    /* renamed from: g, reason: collision with root package name */
    public static final C4155a f51425g = new C4155a(4201, 4096, 1);

    /* renamed from: h, reason: collision with root package name */
    public static final C4155a f51426h = new C4155a(1033, 1024, 1);

    /* renamed from: i, reason: collision with root package name */
    public static final C4155a f51427i = new C4155a(67, 64, 1);

    /* renamed from: j, reason: collision with root package name */
    public static final C4155a f51428j = new C4155a(19, 16, 1);

    /* renamed from: k, reason: collision with root package name */
    public static final C4155a f51429k = new C4155a(285, 256, 0);

    /* renamed from: l, reason: collision with root package name */
    public static final C4155a f51430l = new C4155a(301, 256, 1);

    /* renamed from: a, reason: collision with root package name */
    public final int[] f51431a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f51432b;

    /* renamed from: c, reason: collision with root package name */
    public final C4156b f51433c;

    /* renamed from: d, reason: collision with root package name */
    public final int f51434d;

    /* renamed from: e, reason: collision with root package name */
    public final int f51435e;

    /* renamed from: f, reason: collision with root package name */
    public final int f51436f;

    public C4155a(int i10, int i11, int i12) {
        this.f51435e = i10;
        this.f51434d = i11;
        this.f51436f = i12;
        this.f51431a = new int[i11];
        this.f51432b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f51431a[i14] = i13;
            i13 <<= 1;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f51432b[this.f51431a[i15]] = i15;
        }
        this.f51433c = new C4156b(this, new int[]{0});
    }

    public final int a(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f51432b;
        return this.f51431a[(iArr[i10] + iArr[i11]) % (this.f51434d - 1)];
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GF(0x");
        sb2.append(Integer.toHexString(this.f51435e));
        sb2.append(',');
        return f.j(sb2, this.f51434d, ')');
    }
}
