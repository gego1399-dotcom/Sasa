package z2;

import java.util.Objects;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public Object f58783a;

    /* renamed from: b, reason: collision with root package name */
    public Object f58784b;

    /* renamed from: c, reason: collision with root package name */
    public int f58785c;

    /* renamed from: d, reason: collision with root package name */
    public long f58786d;

    /* renamed from: e, reason: collision with root package name */
    public long f58787e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f58788f;

    /* renamed from: g, reason: collision with root package name */
    public C5377c f58789g = C5377c.f58872c;

    static {
        j0.f.q(0, 1, 2, 3, 4);
    }

    public final long a(int i10, int i11) {
        C5375a a2 = this.f58789g.a(i10);
        if (a2.f58863a != -1) {
            return a2.f58868f[i11];
        }
        return -9223372036854775807L;
    }

    public final int b(long j10) {
        C5375a a2;
        int i10;
        C5377c c5377c = this.f58789g;
        long j11 = this.f58786d;
        int i11 = c5377c.f58874a;
        if (j10 != Long.MIN_VALUE && (j11 == -9223372036854775807L || j10 < j11)) {
            int i12 = 0;
            while (i12 < i11) {
                c5377c.a(i12).getClass();
                c5377c.a(i12).getClass();
                if (0 > j10 && ((i10 = (a2 = c5377c.a(i12)).f58863a) == -1 || a2.a(-1) < i10)) {
                    break;
                }
                i12++;
            }
            if (i12 < i11) {
                if (j11 != -9223372036854775807L) {
                    c5377c.a(i12).getClass();
                    if (0 <= j11) {
                    }
                }
                return i12;
            }
        }
        return -1;
    }

    public final int c(long j10) {
        int i10;
        C5377c c5377c = this.f58789g;
        int i11 = c5377c.f58874a;
        int i12 = i11 - 1;
        if (i12 == i11 - 1) {
            c5377c.a(i12).getClass();
        }
        while (i12 >= 0 && j10 != Long.MIN_VALUE) {
            c5377c.a(i12).getClass();
            if (j10 >= 0) {
                break;
            }
            i12--;
        }
        if (i12 >= 0) {
            C5375a a2 = c5377c.a(i12);
            int i13 = a2.f58863a;
            if (i13 != -1) {
                while (i10 < i13) {
                    int i14 = a2.f58867e[i10];
                    i10 = (i14 == 0 || i14 == 1) ? 0 : i10 + 1;
                }
            }
            return i12;
        }
        return -1;
    }

    public final long d(int i10) {
        this.f58789g.a(i10).getClass();
        return 0L;
    }

    public final int e(int i10) {
        return this.f58789g.a(i10).a(-1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !O.class.equals(obj.getClass())) {
            return false;
        }
        O o3 = (O) obj;
        return Objects.equals(this.f58783a, o3.f58783a) && Objects.equals(this.f58784b, o3.f58784b) && this.f58785c == o3.f58785c && this.f58786d == o3.f58786d && this.f58787e == o3.f58787e && this.f58788f == o3.f58788f && Objects.equals(this.f58789g, o3.f58789g);
    }

    public final boolean f(int i10) {
        C5377c c5377c = this.f58789g;
        int i11 = c5377c.f58874a;
        if (i10 != i11 - 1 || i10 != i11 - 1) {
            return false;
        }
        c5377c.a(i10).getClass();
        return false;
    }

    public final boolean g(int i10) {
        this.f58789g.a(i10).getClass();
        return false;
    }

    public final void h(Object obj, Object obj2, int i10, long j10, long j11, C5377c c5377c, boolean z5) {
        this.f58783a = obj;
        this.f58784b = obj2;
        this.f58785c = i10;
        this.f58786d = j10;
        this.f58787e = j11;
        this.f58789g = c5377c;
        this.f58788f = z5;
    }

    public final int hashCode() {
        Object obj = this.f58783a;
        int hashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.f58784b;
        int hashCode2 = (((hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f58785c) * 31;
        long j10 = this.f58786d;
        int i10 = (hashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f58787e;
        return this.f58789g.hashCode() + ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f58788f ? 1 : 0)) * 31);
    }
}
