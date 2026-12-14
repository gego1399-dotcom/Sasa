package c3;

/* renamed from: c3.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1550C {

    /* renamed from: a, reason: collision with root package name */
    public final Object f23255a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23256b;

    /* renamed from: c, reason: collision with root package name */
    public final int f23257c;

    /* renamed from: d, reason: collision with root package name */
    public final long f23258d;

    /* renamed from: e, reason: collision with root package name */
    public final int f23259e;

    public C1550C(Object obj) {
        this(obj, -1L);
    }

    public final C1550C a(Object obj) {
        if (this.f23255a.equals(obj)) {
            return this;
        }
        return new C1550C(obj, this.f23256b, this.f23257c, this.f23258d, this.f23259e);
    }

    public final boolean b() {
        return this.f23256b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1550C)) {
            return false;
        }
        C1550C c1550c = (C1550C) obj;
        return this.f23255a.equals(c1550c.f23255a) && this.f23256b == c1550c.f23256b && this.f23257c == c1550c.f23257c && this.f23258d == c1550c.f23258d && this.f23259e == c1550c.f23259e;
    }

    public final int hashCode() {
        return ((((((((this.f23255a.hashCode() + 527) * 31) + this.f23256b) * 31) + this.f23257c) * 31) + ((int) this.f23258d)) * 31) + this.f23259e;
    }

    public C1550C(Object obj, long j10) {
        this(obj, -1, -1, j10, -1);
    }

    public C1550C(Object obj, long j10, int i10) {
        this(obj, -1, -1, j10, i10);
    }

    public C1550C(Object obj, int i10, int i11, long j10, int i12) {
        this.f23255a = obj;
        this.f23256b = i10;
        this.f23257c = i11;
        this.f23258d = j10;
        this.f23259e = i12;
    }
}
