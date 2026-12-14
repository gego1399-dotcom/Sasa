package Ig;

import java.lang.reflect.InvocationTargetException;
import java.util.TreeMap;

/* renamed from: Ig.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0526l extends r {

    /* renamed from: q, reason: collision with root package name */
    public static final C0520f f8051q = new C0520f(1);
    public final S n;

    /* renamed from: o, reason: collision with root package name */
    public final C0525k[] f8052o;

    /* renamed from: p, reason: collision with root package name */
    public final w f8053p;

    public C0526l(S s6, TreeMap treeMap) {
        this.n = s6;
        this.f8052o = (C0525k[]) treeMap.values().toArray(new C0525k[treeMap.size()]);
        this.f8053p = w.a((String[]) treeMap.keySet().toArray(new String[treeMap.size()]));
    }

    @Override // Ig.r
    public final Object fromJson(y yVar) {
        try {
            Object e10 = this.n.e();
            try {
                yVar.D();
                while (yVar.hasNext()) {
                    int h6 = yVar.h(this.f8053p);
                    if (h6 == -1) {
                        yVar.j();
                        yVar.N();
                    } else {
                        C0525k c0525k = this.f8052o[h6];
                        c0525k.f8049b.set(e10, c0525k.f8050c.fromJson(yVar));
                    }
                }
                yVar.F();
                return e10;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        } catch (IllegalAccessException unused2) {
            throw new AssertionError();
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            Kg.f.j(e12);
            throw null;
        }
    }

    @Override // Ig.r
    public final void toJson(E e10, Object obj) {
        try {
            e10.b();
            for (C0525k c0525k : this.f8052o) {
                e10.g(c0525k.f8048a);
                c0525k.f8050c.toJson(e10, c0525k.f8049b.get(obj));
            }
            e10.e();
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        }
    }

    public final String toString() {
        return "JsonAdapter(" + this.n + ")";
    }
}
