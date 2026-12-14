package Rd;

import java.util.List;

/* loaded from: classes3.dex */
public final class S {

    /* renamed from: a, reason: collision with root package name */
    public I0 f14046a;

    /* renamed from: b, reason: collision with root package name */
    public List f14047b;

    /* renamed from: c, reason: collision with root package name */
    public List f14048c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f14049d;

    /* renamed from: e, reason: collision with root package name */
    public J0 f14050e;

    /* renamed from: f, reason: collision with root package name */
    public List f14051f;

    /* renamed from: g, reason: collision with root package name */
    public int f14052g;

    /* renamed from: h, reason: collision with root package name */
    public byte f14053h;

    public S() {
    }

    public final T a() {
        I0 i02;
        if (this.f14053h == 1 && (i02 = this.f14046a) != null) {
            return new T(i02, this.f14047b, this.f14048c, this.f14049d, this.f14050e, this.f14051f, this.f14052g);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f14046a == null) {
            sb2.append(" execution");
        }
        if ((1 & this.f14053h) == 0) {
            sb2.append(" uiOrientation");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }

    public final void b(List list) {
        this.f14051f = list;
    }

    public final void c(Boolean bool) {
        this.f14049d = bool;
    }

    public final void d(J0 j02) {
        this.f14050e = j02;
    }

    public final void e(List list) {
        this.f14047b = list;
    }

    public final void f(U u) {
        this.f14046a = u;
    }

    public final void g(List list) {
        this.f14048c = list;
    }

    public final void h(int i10) {
        this.f14052g = i10;
        this.f14053h = (byte) (this.f14053h | 1);
    }

    public S(K0 k02) {
        T t9 = (T) k02;
        this.f14046a = t9.f14054a;
        this.f14047b = t9.f14055b;
        this.f14048c = t9.f14056c;
        this.f14049d = t9.f14057d;
        this.f14050e = t9.f14058e;
        this.f14051f = t9.f14059f;
        this.f14052g = t9.f14060g;
        this.f14053h = (byte) 1;
    }
}
