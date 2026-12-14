package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class b9 {

    /* renamed from: d, reason: collision with root package name */
    public static final long f30158d;

    /* renamed from: e, reason: collision with root package name */
    public static final b9 f30159e;

    /* renamed from: a, reason: collision with root package name */
    public final int f30160a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30161b;

    /* renamed from: c, reason: collision with root package name */
    public final int f30162c;

    static {
        long j10 = 0;
        for (int i10 = 0; i10 < 7; i10++) {
            j10 |= (i10 + 1) << ((int) ((" #(+,-0".charAt(i10) - ' ') * 3));
        }
        f30158d = j10;
        f30159e = new b9(0, -1, -1);
    }

    public b9(int i10, int i11, int i12) {
        this.f30160a = i10;
        this.f30161b = i11;
        this.f30162c = i12;
    }

    public static int e(int i10, int i11, String str) {
        if (i10 == i11) {
            throw C.b(i10 - 1, "missing precision", str);
        }
        int i12 = 0;
        for (int i13 = i10; i13 < i11; i13++) {
            char charAt = (char) (str.charAt(i13) - '0');
            if (charAt >= '\n') {
                throw C.b(i13, "invalid precision character", str);
            }
            i12 = (i12 * 10) + charAt;
            if (i12 > 999999) {
                throw C.a(i10, "precision too large", i11, str);
            }
        }
        if (i12 != 0) {
            return i12;
        }
        if (i11 == i10 + 1) {
            return 0;
        }
        throw C.a(i10, "invalid precision", i11, str);
    }

    public final boolean a() {
        return this == f30159e;
    }

    public final boolean b(int i10, boolean z5) {
        int i11;
        if (a()) {
            return true;
        }
        int i12 = ~i10;
        int i13 = this.f30160a;
        if ((i12 & i13) != 0) {
            return false;
        }
        if ((!z5 && this.f30162c != -1) || (i13 & 9) == 9 || (i11 = i13 & 96) == 96) {
            return false;
        }
        return i11 == 0 || this.f30161b != -1;
    }

    public final boolean c() {
        return (this.f30160a & 128) != 0;
    }

    public final void d(StringBuilder sb2) {
        if (a()) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = this.f30160a & (-129);
            int i12 = 1 << i10;
            if (i12 > i11) {
                break;
            }
            if ((i11 & i12) != 0) {
                sb2.append(" #(+,-0".charAt(i10));
            }
            i10++;
        }
        int i13 = this.f30161b;
        if (i13 != -1) {
            sb2.append(i13);
        }
        int i14 = this.f30162c;
        if (i14 != -1) {
            sb2.append('.');
            sb2.append(i14);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b9) {
            b9 b9Var = (b9) obj;
            if (b9Var.f30160a == this.f30160a && b9Var.f30161b == this.f30161b && b9Var.f30162c == this.f30162c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f30160a * 31) + this.f30161b) * 31) + this.f30162c;
    }
}
