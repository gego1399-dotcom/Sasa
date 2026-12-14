package Rd;

import java.util.List;

/* loaded from: classes3.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public String f14076a;

    /* renamed from: b, reason: collision with root package name */
    public String f14077b;

    /* renamed from: c, reason: collision with root package name */
    public List f14078c;

    /* renamed from: d, reason: collision with root package name */
    public E0 f14079d;

    /* renamed from: e, reason: collision with root package name */
    public int f14080e;

    /* renamed from: f, reason: collision with root package name */
    public byte f14081f;

    public final Y a() {
        String str;
        List list;
        if (this.f14081f == 1 && (str = this.f14076a) != null && (list = this.f14078c) != null) {
            return new Y(str, this.f14077b, list, this.f14079d, this.f14080e);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f14076a == null) {
            sb2.append(" type");
        }
        if (this.f14078c == null) {
            sb2.append(" frames");
        }
        if ((1 & this.f14081f) == 0) {
            sb2.append(" overflowCount");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }

    public final void b(E0 e02) {
        this.f14079d = e02;
    }

    public final void c(List list) {
        if (list == null) {
            throw new NullPointerException("Null frames");
        }
        this.f14078c = list;
    }

    public final void d(int i10) {
        this.f14080e = i10;
        this.f14081f = (byte) (this.f14081f | 1);
    }

    public final void e(String str) {
        this.f14077b = str;
    }

    public final void f(String str) {
        if (str == null) {
            throw new NullPointerException("Null type");
        }
        this.f14076a = str;
    }
}
