package K2;

import java.util.Objects;
import z2.C5379e;

/* renamed from: K2.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0549n {

    /* renamed from: a, reason: collision with root package name */
    public final int f9020a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9021b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9022c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9023d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f9024e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9025f;

    /* renamed from: g, reason: collision with root package name */
    public final C5379e f9026g;

    /* renamed from: h, reason: collision with root package name */
    public final int f9027h;

    /* renamed from: i, reason: collision with root package name */
    public final int f9028i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f9029j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f9030k;

    public C0549n(C0548m c0548m) {
        this.f9020a = c0548m.f9009a;
        this.f9021b = c0548m.f9010b;
        this.f9022c = c0548m.f9011c;
        this.f9023d = c0548m.f9012d;
        this.f9024e = c0548m.f9013e;
        this.f9025f = c0548m.f9014f;
        this.f9026g = c0548m.f9015g;
        this.f9027h = c0548m.f9016h;
        this.f9028i = c0548m.f9017i;
        this.f9029j = c0548m.f9018j;
        this.f9030k = c0548m.f9019k;
    }

    public final C0548m a() {
        C0548m c0548m = new C0548m();
        c0548m.f9009a = this.f9020a;
        c0548m.f9010b = this.f9021b;
        c0548m.f9011c = this.f9022c;
        c0548m.f9012d = this.f9023d;
        c0548m.f9013e = this.f9024e;
        c0548m.f9014f = this.f9025f;
        c0548m.f9015g = this.f9026g;
        c0548m.f9016h = this.f9027h;
        c0548m.f9017i = this.f9028i;
        c0548m.f9018j = this.f9029j;
        c0548m.f9019k = this.f9030k;
        return c0548m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0549n.class != obj.getClass()) {
            return false;
        }
        C0549n c0549n = (C0549n) obj;
        return this.f9020a == c0549n.f9020a && this.f9021b == c0549n.f9021b && this.f9022c == c0549n.f9022c && this.f9023d == c0549n.f9023d && this.f9024e == c0549n.f9024e && this.f9025f == c0549n.f9025f && this.f9027h == c0549n.f9027h && this.f9028i == c0549n.f9028i && this.f9029j == c0549n.f9029j && this.f9030k == c0549n.f9030k && this.f9026g.equals(c0549n.f9026g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f9020a), Integer.valueOf(this.f9021b), Integer.valueOf(this.f9022c), Boolean.valueOf(this.f9023d), Boolean.valueOf(this.f9024e), Integer.valueOf(this.f9025f), this.f9026g, Integer.valueOf(this.f9027h), Integer.valueOf(this.f9028i), Boolean.valueOf(this.f9030k), Boolean.valueOf(this.f9029j));
    }
}
