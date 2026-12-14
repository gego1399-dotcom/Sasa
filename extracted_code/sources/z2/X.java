package z2;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public final int f58855a;

    /* renamed from: b, reason: collision with root package name */
    public final S f58856b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f58857c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f58858d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f58859e;

    static {
        C2.P.L(0);
        C2.P.L(1);
        C2.P.L(3);
        C2.P.L(4);
    }

    public X(S s6, boolean z5, int[] iArr, boolean[] zArr) {
        int i10 = s6.f58807a;
        this.f58855a = i10;
        boolean z6 = false;
        P4.y.k(i10 == iArr.length && i10 == zArr.length);
        this.f58856b = s6;
        if (z5 && i10 > 1) {
            z6 = true;
        }
        this.f58857c = z6;
        this.f58858d = (int[]) iArr.clone();
        this.f58859e = (boolean[]) zArr.clone();
    }

    public final S a() {
        return this.f58856b;
    }

    public final androidx.media3.common.b b(int i10) {
        return this.f58856b.f58810d[i10];
    }

    public final int c() {
        return this.f58856b.f58809c;
    }

    public final boolean d() {
        for (boolean z5 : this.f58859e) {
            if (z5) {
                return true;
            }
        }
        return false;
    }

    public final boolean e(int i10) {
        return this.f58859e[i10];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && X.class == obj.getClass()) {
            X x10 = (X) obj;
            if (this.f58857c == x10.f58857c && this.f58856b.equals(x10.f58856b) && Arrays.equals(this.f58858d, x10.f58858d) && Arrays.equals(this.f58859e, x10.f58859e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f58859e) + ((Arrays.hashCode(this.f58858d) + (((this.f58856b.hashCode() * 31) + (this.f58857c ? 1 : 0)) * 31)) * 31);
    }
}
